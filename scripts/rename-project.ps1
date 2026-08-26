# 文本级换皮辅助：替换 Java 包前缀与 artifact 片段。先 git commit / 备份再跑。
# 读写统一 UTF-8（无 BOM），避免中文 Windows 下 Get-Content/Set-Content 默认 GBK 导致乱码。
param(
    [Parameter(Mandatory = $true)][string]$NewPackage,
    [Parameter(Mandatory = $true)][string]$NewArtifact
)

$ErrorActionPreference = "Stop"
$Root = Split-Path -Parent $PSScriptRoot
$OldPackage = "com.omni.scaffolding"
$OldArtifact = "omni-scaffolding"
$Utf8NoBom = New-Object System.Text.UTF8Encoding $false

function Read-TextUtf8 {
    param([string]$Path)
    [System.IO.File]::ReadAllText($Path, $Utf8NoBom)
}

function Write-TextUtf8 {
    param([string]$Path, [string]$Content)
    [System.IO.File]::WriteAllText($Path, $Content, $Utf8NoBom)
}

Write-Host "Root: $Root"
Write-Host "Package: $OldPackage -> $NewPackage"
Write-Host "Artifact: $OldArtifact -> $NewArtifact"
Write-Host "Encoding: UTF-8 (no BOM)"
Write-Host "WARNING: Best-effort text replace. Review diff before commit."
$ok = Read-Host "Continue? [y/N]"
if ($ok -ne "y" -and $ok -ne "Y") { exit 0 }

$excludePattern = '(\\|/)(\.git|node_modules|target|dist)(\\|/|$)'
$exts = @("*.java", "*.xml", "*.yml", "*.yaml", "*.md", "*.ftl", "*.ts", "*.vue", "*.properties")

Get-ChildItem -Path $Root -Recurse -File -Include $exts | Where-Object {
    $_.FullName -notmatch $excludePattern
} | ForEach-Object {
  try {
    $content = Read-TextUtf8 $_.FullName
  } catch {
    Write-Warning "Skip (read failed): $($_.FullName)"
    return
  }
  if ($content -notmatch [regex]::Escape($OldPackage) -and $content -notmatch [regex]::Escape($OldArtifact)) {
    return
  }
  $next = $content.Replace($OldPackage, $NewPackage).Replace($OldArtifact, $NewArtifact)
  if ($next -ne $content) {
    Write-TextUtf8 $_.FullName $next
    Write-Host "Updated: $($_.FullName)"
  }
}

$OldPath = ($OldPackage -split '\.') -join [IO.Path]::DirectorySeparatorChar
$NewPath = ($NewPackage -split '\.') -join [IO.Path]::DirectorySeparatorChar

function Get-PackageDestPath {
  param([string]$DirFullName)
  $full = $DirFullName -replace '/', [IO.Path]::DirectorySeparatorChar
  if (-not $full.EndsWith($OldPath)) { return $null }
  $prefix = $full.Substring(0, $full.Length - $OldPath.Length).TrimEnd([IO.Path]::DirectorySeparatorChar)
  if ([string]::IsNullOrEmpty($prefix)) {
    return $NewPath
  }
  return Join-Path $prefix $NewPath
}

function Remove-EmptyPackageDirs {
  param([string]$DirPath)
  $current = $DirPath
  while ($current -and (Test-Path $current)) {
    $items = @(Get-ChildItem -LiteralPath $current -Force -ErrorAction SilentlyContinue)
    if ($items.Count -gt 0) { break }
    Remove-Item -LiteralPath $current -Force
    $current = Split-Path -Parent $current
  }
}

foreach ($mod in @("omni-common", "omni-framework", "omni-modules", "omni-demo", "omni-quartz", "omni-admin")) {
  $src = Join-Path (Join-Path $Root $mod) "src"
  if (-not (Test-Path $src)) { continue }
  Get-ChildItem -Path $src -Recurse -Directory -ErrorAction SilentlyContinue |
    Where-Object {
      $full = $_.FullName -replace '/', [IO.Path]::DirectorySeparatorChar
      $full.EndsWith($OldPath)
    } |
    ForEach-Object {
      $dest = Get-PackageDestPath $_.FullName
      if ([string]::IsNullOrEmpty($dest)) { return }
      if ((Resolve-Path -LiteralPath $_.FullName).Path -eq (Resolve-Path -LiteralPath $dest -ErrorAction SilentlyContinue).Path) {
        return
      }
      if (Test-Path $dest) {
        Write-Host "Skip existing: $dest"
        return
      }
      New-Item -ItemType Directory -Path $dest -Force | Out-Null
      Get-ChildItem -LiteralPath $_.FullName -Force | Move-Item -Destination $dest -Force
      Remove-EmptyPackageDirs $_.FullName
      Write-Host "Moved: $($_.FullName) -> $dest"
    }
}

Write-Host "Done. Next:"
Write-Host "  mvn -s .mvn/settings.xml -pl omni-admin -am compile -DskipTests"
Write-Host "  Review remaining 'omni' names (module folders, Docker) manually."
