# ADX 登录 API 修复总结

## 问题现象

**错误信息**: `POST http://49.233.28.182/login 405 (Not Allowed)`

**表现**:
- 前端登录页面提交账号密码
- 返回 405 错误（方法不允许）
- 无法登录系统

---

## 根本原因

### 1. Nginx 配置冲突

**问题配置** (`/etc/nginx/nginx.conf`):
```nginx
server {
    listen       80 default_server;  # ⚠️ 优先级最高
    listen       [::]:80 default_server;
    server_name  _;
    root         /usr/share/nginx/html;

    location / {
        # 空配置，只提供静态文件
    }
}
```

**自定义配置** (`/etc/nginx/conf.d/adx.conf`):
```nginx
server {
    listen 80;  # ❌ 优先级低于 default_server
    server_name 49.233.28.182 adx.ycfog.com;
    
    location /login {
        proxy_pass http://127.0.0.1:8081;
    }
}
```

### 2. Location 匹配顺序

**Nginx 匹配优先级**:
1. `default_server` > 普通 server
2. 所有请求被默认 server 处理
3. 默认 server 只配置了静态文件
4. POST /login 被当作静态文件请求 → 405 错误

---

## 解决方案

### 修复步骤

#### 1. 注释默认 Server 块
```bash
# /etc/nginx/nginx.conf 第45-65行
#    server {
#        listen       80 default_server;
#        ...
#    }
```

#### 2. 配置 API 代理
```nginx
# /etc/nginx/conf.d/adx.conf
location ~ ^/(login|logout|getRouters|...) {
    proxy_pass http://127.0.0.1:8081;
    proxy_set_header Host $host;
    proxy_set_header X-Real-IP $remote_addr;
    proxy_set_header Authorization $http_authorization;
}
```

#### 3. 重新加载 Nginx
```bash
nginx -t
nginx -s reload
```

---

## 验证结果

### 登录 API 测试 ✅

**请求**:
```bash
POST http://127.0.0.1/login
Content-Type: application/json
{
  "username": "shidai",
  "password": "shidai2021!"
}
```

**响应**:
```json
{
  "code": 200,
  "data": {
    "accountType": 0,
    "token": "eyJhbGciOiJIUzUxMiJ9...",
    "userName": "超级管理员"
  },
  "msg": "SUCCESS"
}
```

### getRouters API 测试 ✅

**请求**:
```bash
GET http://127.0.0.1/getRouters
Authorization: Bearer <token>
```

**响应**:
```json
{
  "code": 200,
  "data": [
    {
      "name": "Report",
      "path": "/report",
      "children": [...]
    },
    ...
  ],
  "msg": "SUCCESS"
}
```

---

## 配置的 API 路径

以下路径会被代理到后端 8081:

```
/login              - 登录
/logout             - 登出
/getRouters         - 获取路由
/update             - 更新操作
/report             - 报表
/Dsp, /dsp          - DSP 管理
/channel            - 渠道管理
/slot               - 广告位
/common             - 公共接口
/subjectInfo        - 主体信息
/account            - 账号管理
/creative           - 创意管理
/permission         - 权限
/role               - 角色
...
```

---

## Nginx 配置最佳实践

### Location 匹配优先级
```nginx
1. location = /exact/path       # 精确匹配（最高）
2. location ^~ /prefix          # 前缀匹配（优先）
3. location ~ regex             # 正则匹配（区分大小写）
4. location ~* regex            # 正则匹配（不区分大小写）
5. location /prefix             # 普通前缀匹配（最低）
```

### Server 块优先级
```nginx
listen 80 default_server;  # 最高优先级
listen 80;                 # 普通优先级
```

### 配置文件加载顺序
```nginx
/etc/nginx/nginx.conf
    ├── include /etc/nginx/conf.d/*.conf;
    └── 主配置中的 server 块（优先级高）
```

---

## 问题排查过程

1. ✅ 检查浏览器控制台 → 发现 405 错误
2. ✅ 检查 nginx 访问日志 → 确认请求到达 nginx
3. ✅ 直接测试后端 8081 → 后端正常工作
4. ✅ 测试 nginx 80 端口 → 返回 404
5. ✅ 检查 nginx 配置 → 发现 default_server 冲突
6. ✅ 注释默认配置 → 问题解决 ✅

---

## 修复后的架构

```
浏览器
  │
  ▼
Nginx (80端口)
  ├── /login → 代理到 127.0.0.1:8081 ✅
  ├── /getRouters → 代理到 127.0.0.1:8081 ✅
  ├── /report/* → 代理到 127.0.0.1:8081 ✅
  ├── *.js → 静态文件 (gzip压缩) ✅
  └── /* → index.html (Vue路由) ✅
  │
  ▼
adx-admin (8081) ✅
```

---

## 完成清单

- ✅ 注释默认 server 块
- ✅ 配置 API 代理路径
- ✅ 启用 gzip 压缩
- ✅ 配置静态资源缓存
- ✅ 测试登录接口
- ✅ 测试路由接口
- ✅ 服务正常运行

---

**修复时间**: 2025-10-28 12:45  
**状态**: ✅ 登录功能已修复，可正常使用
