# 钢材订单交付规则模拟系统

一个基于 Vue.js + SpringBoot + MySQL 的钢材订单交付规则模拟系统，支持规则配置与订单模拟两大功能模块。

![Vue.js](https://img.shields.io/badge/Vue.js-3.x-4FC08D?logo=vue.js)
![SpringBoot](https://img.shields.io/badge/SpringBoot-2.7.18-6DB33F?logo=spring-boot)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?logo=mysql)
![MyBatis-Plus](https://img.shields.io/badge/MyBatis--Plus-latest-FF6C00)

## 📋 目录

- [技术栈](#-技术栈)
- [系统功能](#-系统功能)
- [快速开始](#-快速开始)
- [项目结构](#-项目结构)
- [API 接口](#-api-接口)
- [计算规则说明](#-计算规则说明)
- [示例数据](#-示例数据)
- [开发指南](#-开发指南)
- [常见问题](#-常见问题)
- [注意事项](#-注意事项)

## 🛠 技术栈

### 前端
- **框架**: Vue 3 (Composition API)
- **构建工具**: Vite
- **UI 组件库**: Element Plus
- **路由**: Vue Router
- **HTTP 客户端**: Axios

### 后端
- **框架**: SpringBoot 2.7.18
- **ORM**: MyBatis-Plus
- **JDK 版本**: 1.8
- **构建工具**: Maven 3.6+

### 数据库
- **数据库**: MySQL 8.0+

## ✨ 系统功能

### 1. 规则配置模块

#### 品类管理
- 配置钢材品类（如螺纹钢、热轧卷板等）
- 设置生产周期调整天数
- 支持增删改查操作

#### 区域管理
- 配置客户所在区域（如华东、华北、华南等）
- 设置运输附加费用（元/吨）
- 支持区域优先级管理

#### 运输方式管理
- 配置运输方式（公路、铁路、水路等）
- 设置基础运输时间（天）
- 设置基础运输费用（元/吨）

#### 数量规则管理
- 配置不同数量区间的生产周期调整规则
- 设置规则优先级
- 支持灵活的数量阈值配置

### 2. 订单模拟模块

- 输入订单信息（品类、数量、区域、运输方式）
- 自动计算交付时间和运输费用
- 展示详细的规则命中说明
- 支持订单模拟历史记录

## 🚀 快速开始

### 环境要求

| 软件 | 版本要求 | 可选 |
|------|---------|------|
| JDK | 1.8+ | 必需 |
| Node.js | 14+ | 必需 |
| MySQL | 8.0+ | 必需 |
| Maven | 3.6+ | 必需 |

### 1. 克隆项目

```bash
git clone <repository-url>
cd demo-test
```

### 2. 数据库配置

#### 创建数据库和表

```bash
# 方式一：使用 MySQL 命令行（推荐）
mysql -u root -p < backend/src/main/resources/sql/schema.sql

# 方式二：手动执行 SQL
# 1. 登录 MySQL
mysql -u root -p

# 2. 创建数据库
CREATE DATABASE IF NOT EXISTS steel_order_simulation 
DEFAULT CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

# 3. 使用数据库
USE steel_order_simulation;

# 4. 执行 schema.sql 中的建表语句
```

#### 修改数据库连接

编辑 `backend/src/main/resources/application.yml` 文件：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/steel_order_simulation?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
    username: your_username  # 修改为你的数据库用户名
    password: your_password  # 修改为你的数据库密码
```

### 3. 启动后端服务

```bash
# 进入后端目录
cd backend

# 方式一：使用 Maven 运行
mvn spring-boot:run

# 方式二：先打包再运行
mvn clean package
java -jar target/steel-order-simulation-0.0.1-SNAPSHOT.jar
```

后端服务将在 **http://localhost:9090** 启动

**验证后端服务**:
```bash
curl http://localhost:9090/api/steel-categories
```

### 4. 启动前端服务

```bash
# 进入前端目录
cd frontend

# 安装依赖
npm install

# 启动开发服务器
npm run dev
```

前端服务将在 **http://localhost:5173** 启动

**访问系统**: 打开浏览器访问 http://localhost:5173

## 📁 项目结构

```
demo-test/
├── backend/                    # 后端项目
│   ├── src/main/java/
│   │   └── com/example/steel/
│   │       ├── controller/    # 控制器层 - REST API 接口
│   │       ├── service/       # 服务层 - 业务逻辑处理
│   │       ├── mapper/        # DAO 层 - 数据访问
│   │       ├── entity/        # 实体类 - 数据库映射
│   │       ├── dto/           # 数据传输对象
│   │       └── common/        # 公共类 - 通用响应等
│   ├── src/main/resources/
│   │   ├── sql/              # SQL 脚本 - 数据库初始化
│   │   └── application.yml   # 配置文件
│   └── pom.xml               # Maven 配置
└── frontend/                  # 前端项目
    ├── public/               # 静态资源
    ├── src/
    │   ├── api/              # API 接口封装
    │   ├── assets/           # 资源文件
    │   ├── components/       # 公共组件
    │   ├── views/            # 页面组件
    │   ├── router/           # 路由配置
    │   ├── App.vue          # 根组件
    │   └── main.js          # 入口文件
    ├── index.html           # HTML 模板
    ├── package.json         # 依赖配置
    └── vite.config.js       # Vite 配置
```

## 🔌 API 接口

### 规则配置接口

#### 钢材品类管理
| 方法 | 路径 | 描述 |
|------|------|------|
| GET | `/api/steel-categories` | 获取所有品类 |
| GET | `/api/steel-categories/{id}` | 获取单个品类 |
| POST | `/api/steel-categories` | 新增品类 |
| PUT | `/api/steel-categories/{id}` | 修改品类 |
| DELETE | `/api/steel-categories/{id}` | 删除品类 |

#### 区域管理
| 方法 | 路径 | 描述 |
|------|------|------|
| GET | `/api/regions` | 获取所有区域 |
| GET | `/api/regions/{id}` | 获取单个区域 |
| POST | `/api/regions` | 新增区域 |
| PUT | `/api/regions/{id}` | 修改区域 |
| DELETE | `/api/regions/{id}` | 删除区域 |

#### 运输方式管理
| 方法 | 路径 | 描述 |
|------|------|------|
| GET | `/api/transport-methods` | 获取所有运输方式 |
| GET | `/api/transport-methods/{id}` | 获取单个运输方式 |
| POST | `/api/transport-methods` | 新增运输方式 |
| PUT | `/api/transport-methods/{id}` | 修改运输方式 |
| DELETE | `/api/transport-methods/{id}` | 删除运输方式 |

#### 数量规则管理
| 方法 | 路径 | 描述 |
|------|------|------|
| GET | `/api/quantity-rules` | 获取所有数量规则 |
| GET | `/api/quantity-rules/{id}` | 获取单个数量规则 |
| POST | `/api/quantity-rules` | 新增数量规则 |
| PUT | `/api/quantity-rules/{id}` | 修改数量规则 |
| DELETE | `/api/quantity-rules/{id}` | 删除数量规则 |

### 订单模拟接口

| 方法 | 路径 | 描述 |
|------|------|------|
| POST | `/api/order/simulate` | 订单模拟计算 |

**请求示例**:
```json
{
  "categoryId": 1,
  "quantity": 500,
  "regionId": 1,
  "transportMethodId": 1
}
```

**响应示例**:
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "totalDeliveryDays": 9,
    "totalTransportCost": 40000,
    "productionCycleDays": 7,
    "transportDays": 2,
    "categoryAdjustment": 0,
    "quantityRuleAdjustment": 2,
    "baseTransportCost": 80,
    "regionAdditionalCost": 0
  }
}
```

## 📊 计算规则说明

### 生产周期计算

**公式**:
```
实际生产周期 = 基础生产周期 + 数量规则调整 + 品类调整
```

- **基础生产周期**: 5 天（固定值）
- **数量规则调整**: 根据订单数量匹配最大条件的规则（优先级高的优先）
- **品类调整**: 根据钢材品类配置调整（可为负数）

**计算示例**:
```
订单数量：500 吨
品类：螺纹钢（调整：0 天）
命中规则：≥300 吨（+2 天）

生产周期 = 5 + 2 + 0 = 7 天
```

### 运输费用计算

**公式**:
```
总运费 = (基础运费 + 区域附加费) × 订单数量
```

- **基础运费**: 根据运输方式配置（元/吨）
- **区域附加费**: 根据客户区域配置（元/吨）

**计算示例**:
```
运输方式：公路（80 元/吨）
区域：华东（0 元/吨）
订单数量：500 吨

总运费 = (80 + 0) × 500 = 40,000 元
```

### 总交付时间

**公式**:
```
总交付时间 = 生产周期 + 运输时间
```

**计算示例**:
```
生产周期：7 天
运输时间：2 天（公路运输）

总交付时间 = 7 + 2 = 9 天
```

## 📦 示例数据

系统初始化时会自动插入以下示例数据：

### 钢材品类
| ID | 名称 | 生产周期调整 |
|----|------|-------------|
| 1 | 螺纹钢 | 0 天 |
| 2 | 热轧卷板 | +1 天 |

### 区域
| ID | 名称 | 附加费用 |
|----|------|---------|
| 1 | 华东 | 0 元/吨 |
| 2 | 华北 | +5 元/吨 |
| 3 | 华南 | +10 元/吨 |

### 运输方式
| ID | 名称 | 运输时间 | 基础费用 |
|----|------|---------|---------|
| 1 | 公路 | 2 天 | 80 元/吨 |
| 2 | 铁路 | 3 天 | 60 元/吨 |

### 数量规则
| ID | 最小数量 | 生产周期调整 | 优先级 |
|----|---------|-------------|--------|
| 1 | 300 | +2 天 | 1 |
| 2 | 800 | +4 天 | 2 |

## 💻 开发指南

### 后端开发

#### 添加新的实体

1. 在 `entity` 包创建实体类
2. 在 `mapper` 包创建 Mapper 接口
3. 在 `service` 包创建 Service 类
4. 在 `controller` 包创建 Controller 类

#### 代码规范
- 使用 `@RestController` 注解 REST 控制器
- 使用 `Result` 类统一返回格式
- 使用 MyBatis-Plus 的 `BaseMapper` 简化 DAO 层

### 前端开发

#### 添加新页面

1. 在 `views` 目录创建 Vue 组件
2. 在 `router/index.js` 添加路由配置
3. 在 `api/index.js` 添加 API 接口
4. 在 `Layout.vue` 添加菜单项

#### 代码规范
- 使用 Composition API (setup 语法糖)
- 使用 Element Plus 组件库
- 使用 Axios 进行 HTTP 请求

## ❓ 常见问题

### 1. 后端启动失败

**问题**: 数据库连接失败
```
com.mysql.cj.jdbc.exceptions.CommunicationsException: Communications link failure
```

**解决方案**:
- 检查 MySQL 服务是否启动
- 检查 `application.yml` 中的数据库配置
- 确认数据库 `steel_order_simulation` 已创建

### 2. 前端启动失败

**问题**: 依赖安装失败
```
npm ERR! code ENOENT
```

**解决方案**:
```bash
# 清理缓存
npm cache clean --force

# 删除 node_modules 和 package-lock.json
rm -rf node_modules package-lock.json

# 重新安装
npm install
```

### 3. 跨域问题

**问题**: 前端请求后端时出现跨域错误
```
Access to XMLHttpRequest has been blocked by CORS policy
```

**解决方案**:
- 后端已配置 `CorsConfig.java`，检查是否被修改
- 确认后端服务已正常启动

### 4. 端口被占用

**问题**: 端口 9090 或 5173 被占用

**解决方案**:
```yaml
# 修改后端端口 (application.yml)
server:
  port: 9091  # 改为其他端口
```

```javascript
// 修改前端连接地址 (frontend/src/api/request.js)
const request = axios.create({
  baseURL: 'http://localhost:9091', // 改为实际端口
  timeout: 5000
})
```

## ⚠️ 注意事项

1. **数据库配置**
   - 确保 MySQL 数据库已启动并且配置正确
   - 建议使用 MySQL 8.0+ 版本
   - 数据库字符集建议使用 utf8mb4

2. **端口配置**
   - 如果端口 9090 被占用，可以修改 `application.yml` 中的端口配置
   - 前端默认连接后端地址为 http://localhost:9090

3. **前端配置**
   - 如有需要可在 `frontend/src/api/request.js` 中修改后端地址
   - 生产环境部署时需要修改 API 基础 URL

4. **数据备份**
   - 定期备份数据库数据
   - 可使用 `mysqldump` 工具进行备份

5. **性能优化**
   - 生产环境建议开启 SQL 慢查询日志
   - 前端生产构建使用 `npm run build`

## 📝 开发团队

如有问题，请联系开发团队或提交 Issue。

## 📄 许可证

MIT License
