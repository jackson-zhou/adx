# Infra 指南

此目录集中管理容器化与 CI/CD 相关配置，便于本地一键启动与线上部署。

## Docker Compose

`docker-compose.yml` 定义了以下服务：

- `mysql`：MySQL 8.4，默认数据库 `adx`。
- `redis`：Redis 7.4，默认端口 6379。
- `adx-rtb`：基于 Java 21 的 Spring Boot 后端，监听 18080。
- `adx-frontend`：基于 Nginx 的静态前端，默认 80 端口并映射到宿主 5173。

### 启动

```bash
cd infra
MYSQL_ROOT_PASSWORD=secret MYSQL_DATABASE=adx docker compose up --build
```

首次启动会初始化数据库数据卷 `mysql-data`，如需重置请删除该卷。

## CI/CD

GitHub Actions 工作流 `.github/workflows/ci.yml` 将在每次提交时执行：

1. 后端：`mvn -B test`。
2. 前端：`npm install` + `npm run build`。

可扩展加入 Docker 构建、镜像推送或 K8s 部署流水线。

