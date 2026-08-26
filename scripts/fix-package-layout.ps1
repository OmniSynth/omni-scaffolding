# 修复 rename-project 错误移动导致的 com/omni/com/omin/vitality 目录结构。
param(
    [string]$Root = (Split-Path -Parent $PSScriptRoot)
)

$mods = @("omni-common", "omni-framework", "omni-modules", "omni-demo", "omni-quartz", "omni-admin")
$wrongSuffix = "com\omni\com\omin\vitality"
$rightSuffix = "com\omin\vitality"

function Remove-EmptyDirs {
    param([string]$Path)
    $current = $Path
    while ($current -and (Test-Path $current)) {
        $items = @(Get-ChildItem -LiteralPath $current -Force -ErrorAction SilentlyContinue)
        if ($items.Count -gt 0) { break }
        Remove-Item -LiteralPath $current -Force
        $current = Split-Path -Parent $current
    }
}

foreach ($mod in $mods) {
    $src = Join-Path (Join-Path $Root $mod) "src"
    if (-not (Test-Path $src)) { continue }
    Get-ChildItem -Path $src -Recurse -Directory -ErrorAction SilentlyContinue |
        Where-Object {
            $full = $_.FullName -replace "/", "\"
            $full.EndsWith($wrongSuffix)
        } |
        ForEach-Object {
            $wrong = $_.FullName
            $prefix = $wrong.Substring(0, $wrong.Length - $wrongSuffix.Length).TrimEnd("\")
            $right = Join-Path $prefix $rightSuffix
            if (Test-Path $right) {
                Write-Host "Skip existing: $right"
                return
            }
            New-Item -ItemType Directory -Path $right -Force | Out-Null
            Get-ChildItem -LiteralPath $wrong -Force | Move-Item -Destination $right -Force
            Remove-EmptyDirs $wrong
            Write-Host "Fixed: $wrong -> $right"
        }
}

Write-Host "Package layout repair done."

foreach ($mod in $mods) {
    foreach ($scope in @("main", "test")) {
        $omniRoot = Join-Path (Join-Path (Join-Path (Join-Path $Root $mod) "src") $scope) "java\com\omni"
        if (-not (Test-Path $omniRoot)) { continue }
        Remove-EmptyDirs (Join-Path $omniRoot "scaffolding")
        Remove-EmptyDirs $omniRoot
    }
}

Write-Host "Removed empty legacy package directories."
