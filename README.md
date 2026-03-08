# 旅游攻略分享平台

## 环境要求

- Java 17
- Node.js 18+
- MySQL 8.0+
- Maven（可选，项目含 mvnw 可自动下载）

## 数据库配置

1. 在 MySQL 中创建数据库：`CREATE DATABASE travel_guide CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;`
2. 修改 `backend/src/main/resources/application.properties` 中的数据库用户名和密码（默认 root/root）

## 启动步骤

### 1. 启动后端

双击运行：**`backend/start_backend.bat`**

若 JDK 17 安装路径不同，请编辑 `start_backend.bat` 修改 `JAVA_HOME`。

### 2. 启动前端

```bash
cd frontend
npm install
npm run dev
```

或双击 `frontend/start_frontend.bat`（需先执行 `npm install`）

### 3. 访问

- 前端：http://localhost:5173
- 后端 API：http://localhost:8080/api

## 项目结构

```
travel/
├── backend/          # Spring Boot 后端
│   ├── start_backend.bat
│   └── src/
└── frontend/         # Vue 3 + Vite 前端
    └── src/
```
