# AdX RTB (现代化版本)

基于 **Java 21 + Spring Boot 3.3** 的实时竞价服务。与旧版数据库复用，同步引入 Spring Security 6、MyBatis-Plus 3.5+、Redis、SpringDoc 等基础组件，以便后续逐步补齐业务能力。

## 快速开始

```bash
cd adx-rtb
mvn spring-boot:run \
  -Dspring-boot.run.profiles=local \
  -DDB_USERNAME=xxx -DDB_PASSWORD=xxx
```

或使用环境变量：

```bash
export DB_URL=jdbc:mysql://db-host:3306/adx?serverTimezone=UTC
export DB_USERNAME=adx
export DB_PASSWORD=secret
export REDIS_HOST=redis-host
mvn clean package
java -jar target/adx-rtb-1.0.0-SNAPSHOT.jar
```

## 功能概览

- `/api/probe/db`：执行 `SELECT 1` 验证 MySQL 连接。
- `/api/probe/redis`：对 Redis 发送 `PING` 验证缓存节点可用性。
- `/swagger-ui`：SpringDoc 提供的在线 API 文档。
- `management/endpoints`：Actuator 暴露健康检查、Prometheus 指标等。

后续将在此模块实现竞价入口、策略管理、监控告警等核心能力。

