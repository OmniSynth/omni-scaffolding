# 采纳本脚手架（换皮 / 裁剪）

从 clone 到自己的业务工程时，建议按下列清单操作。不必一次做完；按项目需要勾选。

## 1. 改名（包名 / 应用名）

| 项 | 位置 |
|----|------|
| Maven `groupId` / `artifactId` / 版本 | 根 `pom.xml` 与各子模块 `pom.xml` |
| Java 包名 `com.omni.scaffolding` | `omni-*/src/main/java`、测试、`mapper` XML namespace |
| Spring 应用名 / 日志前缀 | `omni-admin/.../application.yml`（`spring.application.name`） |
| 前端标题 | `omni-web/.env*` 的 `VITE_APP_TITLE`；登录页文案 |
| Docker / Compose 服务名 | `docker-compose.yml`、`Dockerfile` |

可用脚本（**请先提交或备份**；脚本只做文本替换提示，复杂重构仍建议 IDE Rename）：

```bash
# Linux / macOS
./scripts/rename-project.sh com.yourcorp.yourapp your-app

# Windows PowerShell
.\scripts\rename-project.ps1 -NewPackage com.yourcorp.yourapp -NewArtifact your-app
```

> **Windows 注意**：请用仓库内 `rename-project.ps1`（已按 UTF-8 无 BOM 读写）。勿用旧版或自行 `Get-Content`/`Set-Content` 批量替换，否则中文注释/文案会乱码。若已乱码且未提交：`git checkout -- .` 或 `git restore .` 恢复后再跑脚本。

替换后务必执行：

```bash
mvn -s .mvn/settings.xml -pl omni-admin -am compile -DskipTests
cd omni-web && npm run build
```

## 2. 裁剪可选依赖

| 能力 | 关闭方式 | 可删模块/依赖 |
|------|----------|----------------|
| Demo 业务 | 从 `omni-admin/pom.xml` 去掉 `omni-demo` | 整个 `omni-demo` |
| Kafka | `OMNI_KAFKA_ENABLED=false`（默认） | demo 内 Kafka 演示即可删 |
| Elasticsearch | `OMNI_ELASTICSEARCH_ENABLED=false`（默认） | 同上 |
| Quartz | `OMNI_QUARTZ_ENABLED=false` | 可去掉 `omni-quartz` 依赖与菜单 |
| 代码生成 | 非 prod 才注册；prod 自然不可用 | `modules/tool/gen` |
| 开放 API | 不用第三方调用时可删 `modules/open`、相关菜单与 `OpenApiAuthFilter` 配置 | 管理端 `views/open/` |

依赖方向仍须：`admin → modules/demo/quartz → framework → common`。

业务 Redis 一律走 `RedisService`（`omni-framework`），不要再注入 `StringRedisTemplate`。

## 3. 生产密钥与登录安全

务必用环境变量覆盖（见 `.env.example`）：

- `OMNI_JWT_SECRET`（≥32 字节）
- `OMNI_ADMIN_INITIAL_PASSWORD`
- DB / Redis 密码

建议生产加强（`application-prod.yml` 或环境变量）：

```yaml
omni:
  security:
    captcha:
      enabled: true
    login-lock:
      enabled: true
      max-failures: 5
      lock-seconds: 900
    session-limit:
      enabled: true
      max-devices: 3
    password-policy:
      min-length: 8
      require-uppercase: true
      require-lowercase: true
      require-digit: true
      require-special: false
      force-change-on-create: true
      force-change-on-reset: true
```

开发默认验证码关闭、密码策略较宽松（兼容种子账号 `admin123`）；**生产**在 `application-prod.yml` 默认开启验证码并提高密码强度，可用环境变量覆盖。

## 4. 数据库

| 环境 | `ddl-auto` | 说明 |
|------|------------|------|
| 开发（`dev`） | `update` | 改 Entity 后重启可建表/补列，便于换皮联调 |
| 生产（`prod`） | **`validate`** | **禁止**静默改表；发布前用 [`sql/`](../sql/)（或等价审阅脚本）变更 Schema |
| 测试（`test`） | `update`（H2） | 集成测试自建表 |

- 空库种子：`omni-admin/src/main/resources/db/seed.sql`（`DataSeedRunner` 仅在无用户时执行；admin 首次登录须改密）
- 关联表也需有轻量 Entity；Quartz 表由 `initialize-schema=always` 创建
- 单库开发只注册 `master`，勿配同址 slave
- 本地 DB/Redis 地址与口令用环境变量（见 `.env.example`），勿把实验室真实口令写进 `application-dev.yml`

## 5. 前端

- API 基路径由 `omni-web/src/utils/request.ts` 处理
- 菜单 `component` 与菜单表一致；权限码与 `v-permission` / `@PreAuthorize` 同名
- 登录：先请求 `/api/auth/login-ticket`，再带 `X-Omni-Login-Ticket` 登录；**勿**在前端配置签名密钥

## 6. 自检

```text
[ ] 包名/应用名已替换且能编译
[ ] 已去掉不需要的 demo / 中间件
[ ] 生产密钥已外置
[ ] Entity / seed 可空库启动
[ ] CI 绿（`.github/workflows/ci.yml`）
[ ] 登录：验证码 / 锁定 / 并发设备上限 / 改密策略符合环境预期
```
