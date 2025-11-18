# 快速开始

## 环境要求

- Java 21
- Node.js 20+
- Maven 3.8+
- Docker & Docker Compose（可选）

## 启动步骤

### 1. 启动基础设施

```bash
cd infra
docker compose up -d
```

这将启动 MySQL 和 Redis。

### 2. 启动 RTB 服务

```bash
cd adx-rtb
mvn spring-boot:run
```

服务将在 `http://localhost:18080` 启动。

### 3. 启动 Admin 服务

```bash
cd adx-admin
mvn spring-boot:run
```

服务将在 `http://localhost:18081` 启动（或配置的端口）。

### 4. 启动前端

```bash
cd adx-frontend
npm install
npm run dev
```

前端将在 `http://localhost:5173` 启动。

## 访问

- 前端界面: http://localhost:5173
- RTB API 文档: http://localhost:18080/swagger-ui
- Admin API 文档: http://localhost:18081/swagger-ui

## 默认账号

- 用户名: admin
- 密码: password（或根据实际配置）

## 数据库配置

确保数据库连接配置正确：
- 数据库名: adx
- 用户名: root
- 密码: root（或根据实际配置）

详细配置请参考各模块的 `application.yml`。
