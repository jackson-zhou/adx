# API 端点文档

## RTB 模块 API

### 探活接口
- `GET /api/probe/db` - 检测数据库连接
- `GET /api/probe/redis` - 检测 Redis 连接

### 竞价接口
- `POST /api/bid/decide` - 竞价决策（简化版）

### 投放计划接口
- `GET /api/campaigns/active` - 获取活跃投放计划列表
- `GET /api/campaigns/{id}` - 根据 ID 查询投放计划

## Admin 模块 API

### 认证接口
- `POST /api/auth/login` - 用户登录
- `POST /api/auth/logout` - 用户登出

### 用户管理接口
- `GET /api/users` - 获取用户列表
- `GET /api/users/{id}` - 根据 ID 获取用户
- `POST /api/users` - 创建用户
- `PUT /api/users/{id}` - 更新用户
- `PUT /api/users/{id}/status` - 更新用户状态
- `PUT /api/users/{id}/password` - 更新用户密码

### 广告位管理接口
- `GET /api/slots` - 获取广告位列表
- `GET /api/slots/{id}` - 根据 ID 获取广告位
- `POST /api/slots` - 创建广告位
- `PUT /api/slots/{id}` - 更新广告位
- `DELETE /api/slots/{id}` - 删除广告位
- `GET /api/slots/names` - 获取广告位名称列表

### 创意管理接口
- `GET /api/creatives` - 获取创意列表
- `GET /api/creatives/{id}` - 根据 ID 获取创意
- `POST /api/creatives` - 创建创意
- `PUT /api/creatives/{id}` - 更新创意
- `DELETE /api/creatives/{id}` - 删除创意
- `POST /api/creatives/{id}/audit` - 审核创意

### DSP 管理接口
- `GET /api/dsps` - 获取 DSP 列表
- `GET /api/dsps/{id}` - 根据 ID 获取 DSP
- `POST /api/dsps` - 创建 DSP
- `PUT /api/dsps/{id}` - 更新 DSP
- `PUT /api/dsps/{id}/status` - 更新 DSP 状态
- `GET /api/dsps/{id}/slots` - 获取 DSP 广告位列表
- `GET /api/dsps/slots/{slotId}` - 根据 ID 获取 DSP 广告位
- `POST /api/dsps/slots` - 创建 DSP 广告位
- `PUT /api/dsps/slots/{slotId}` - 更新 DSP 广告位
- `DELETE /api/dsps/slots/{slotId}` - 删除 DSP 广告位

## 前端页面路由

- `/` - 仪表盘
- `/login` - 登录页面
- `/campaigns` - 投放计划列表
- `/slots` - 广告位管理
- `/creatives` - 创意管理
- `/dsps` - DSP 管理
- `/users` - 用户管理

## API 文档

所有 API 文档可通过 Swagger UI 访问：
- RTB 服务: `http://localhost:18080/swagger-ui`
- Admin 服务: `http://localhost:18081/swagger-ui`（如果配置了不同端口）

