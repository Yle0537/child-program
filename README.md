# 少儿编程俱乐部管理系统

少儿编程俱乐部管理系统是一个集成了后台管理、前端展示和客户端应用的综合性管理系统，用于管理少儿编程课程、用户、订单等相关业务。

## 项目结构

```
child-program/
├── child-program-backend/     # 后端服务 (Java + Spring Boot)
├── child-program-frontend/    # 前端管理后台 (Vue 3 + Element Plus)
└── child-program-client/      # 客户端网站 (Vue 3)
```

## 技术栈

### 后端 (child-program-backend)
- Java 17
- Spring Boot 3.3.0
- Spring Security
- MyBatis 3.0.3
- MySQL 8.2.0
- Redis
- JWT 0.9.1
- Maven 3.13.0
- Druid 1.2.23
- PageHelper 2.1.0

### 前端管理后台 (child-program-frontend)
- Vue 3.4.31
- Element Plus 2.7.6
- Vue Router 4.4.0
- Pinia 2.1.7
- Axios 0.28.1
- ECharts 5.5.1
- Vite 5.3.2

### 客户端网站 (child-program-client)
- Vue 3.5.12
- Vue Router 4.4.5
- Pinia 2.2.6
- Axios 1.7.7
- Vue I18n 10.0.4
- SweetAlert2 11.14.5
- GSAP (动画库)
- Vite 5.4.10

## 功能模块

### 后端功能
- 用户管理 (注册、登录、权限控制)
- 课程管理 (课程列表、详情、分类)
- 博客管理 (文章发布、教师推荐)
- 订单管理 (课程购买、支付记录)
- 活动管理 (编程活动、赛事信息)
- 会员系统 (VIP等级、特权设置)
- 购物车系统
- 意见反馈
- 系统监控 (缓存监控、服务器状态)
- 数据字典
- 参数配置
- 定时任务

### 前端管理后台
- 仪表板
- 系统管理 (用户、角色、菜单、部门、岗位)
- 课程管理 (课程、教师、分类)
- 博客管理 (文章、详情)
- 订单管理
- 活动管理
- 会员管理
- 意见反馈
- 系统监控 (缓存、服务器、操作日志)
- 系统工具 (代码生成、系统接口)

### 客户端网站
- 首页展示
- 课程浏览
- 博客阅读
- 活动参与
- 会员购买
- 购物车
- 用户账户
- 联系我们

## 环境要求

### 后端
- JDK 17+
- MySQL 8.0+
- Redis 5.0+
- Maven 3.6+

### 前端
- Node.js 16+
- npm 8+ 或 yarn

## 快速开始

### 后端服务启动

1. 创建数据库并导入数据
   ```sql
   CREATE DATABASE child_program DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```
2. 修改 `child-program-backend/child-api/src/main/resources/application.yml` 中的数据库和Redis配置
3. 在项目根目录执行：
   ```bash
   cd child-program-backend
   mvn clean install
   mvn spring-boot:run
   ```

### 前端管理后台启动

```bash
cd child-program-frontend
npm install
npm run dev
```

### 客户端网站启动

```bash
cd child-program-client
npm install
npm run dev
```

## 构建部署

### 后端打包
```bash
cd child-program-backend
mvn clean package
```

### 前端构建
```bash
# 管理后台
cd child-program-frontend
npm run build:prod

# 客户端网站
cd child-program-client
npm run build
```

## 配置说明

### 后端配置
主要配置文件位于 `child-program-backend/child-api/src/main/resources/`:
- `application.yml`: 主配置文件
- `application-druid.yml`: 数据库连接池配置
- `mybatis/mybatis-config.xml`: MyBatis配置

### 前端配置
- `child-program-frontend/src/config`: 前端配置文件
- `child-program-client/src/config`: 客户端配置文件

## 项目特点

1. **前后端分离架构**: 使用现代化的前后端分离架构，便于维护和扩展
2. **权限管理系统**: 完整的RBAC权限控制，支持菜单、按钮级别权限
3. **响应式设计**: 前端界面支持多种设备访问
4. **丰富组件库**: 基于Element Plus封装了丰富的业务组件
5. **代码生成**: 提供代码生成器，快速生成CRUD代码
6. **系统监控**: 集成Redis监控、服务器状态监控等功能
7. **国际化支持**: 支持多语言切换

## 开发规范

### 后端开发规范
- 遵循RESTful API设计规范
- 使用统一结果返回格式
- 统一异常处理机制
- 代码注释完整，关键业务逻辑需有详细说明

### 前端开发规范
- 使用ESLint进行代码检查
- 组件化开发，提高代码复用性
- 样式使用SCSS预处理器
- 遵循Vue 3 Composition API最佳实践

## 项目截图

(此处可添加项目界面截图)

## 贡献指南

1. Fork 本仓库
2. 创建功能分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 开启 Pull Request

## 许可证

本项目仅供学习交流使用。

## 联系方式

- 项目地址: [https://github.com/your-username/child-program](https://github.com/your-username/child-program)
- 邮箱: your-email@example.com

## 鸣谢

- [Vue.js](https://vuejs.org/)
- [Element Plus](https://element-plus.org/)
- [Spring Boot](https://spring.io/projects/spring-boot)
- [GSAP](https://greensock.com/gsap/)