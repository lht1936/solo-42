# SSL 证书监控工具

一个用于监控SSL证书状态的全栈应用，支持证书链检测和批量域名监控。

## 功能特性

- 输入域名获取SSL证书信息
- 展示证书有效期、签发机构、加密算法、SAN域名列表
- 检测证书链完整性
- 批量监控多个域名
- 到期提醒订阅功能

## 技术栈

- 后端：Java + Spring Boot
- 前端：React + TypeScript + Vite
- 数据存储：H2 Database (开发环境)

## 项目结构

```
solo-42/
├── backend/          # Java Spring Boot 后端
├── frontend/         # React 前端
└── README.md
```

## 快速开始

### 后端启动

```bash
cd backend
./mvnw spring-boot:run
```

后端运行在 http://localhost:8080

### 前端启动

```bash
cd frontend
npm install
npm run dev
```

前端运行在 http://localhost:5173

## API 接口

### 获取证书信息

```
GET /api/certificate?domain={domain}
```

### 批量监控

```
POST /api/monitor
GET /api/monitor
DELETE /api/monitor/{id}
```
