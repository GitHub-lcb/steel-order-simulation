# 钢材订单交付规则模拟系统 Spec

## Why
钢材交易中，订单交付时间和运输费用的计算涉及多个因素（钢材品类、数量、客户区域、运输方式等），通过可配置的规则系统实现自动化计算，提高工作效率和准确性。

## What Changes
- 创建钢材订单交付规则模拟系统的完整规格文档
- 设计规则配置模块：钢材品类、区域配置、运输方式、数量规则
- 设计订单模拟模块：根据规则计算交付时间和运输费用
- 输出规则命中说明供用户理解计算过程

## Impact
- 后端：SpringBoot + JDK8 + MySQL8 架构
- 前端：Vue.js + frontend-design 设计
- 数据库：使用本地 MySQL 数据库 steel_order_simulation
- CORS 跨域配置支持前后端分离开发

## ADDED Requirements

### Requirement: 规则配置模块
系统需支持配置以下规则信息：

#### Scenario: 钢材品类管理
- **WHEN** 用户新增/修改/删除钢材品类
- **THEN** 品类信息持久化到数据库，包括品类名称和生产周期调整天数

#### Scenario: 区域配置管理
- **WHEN** 用户新增/修改/删除区域配置
- **THEN** 区域信息持久化到数据库，包括区域名称和运输附加费用

#### Scenario: 运输方式管理
- **WHEN** 用户新增/修改/删除运输方式
- **THEN** 运输方式信息持久化到数据库，包括运输方式名称、基础运输时间（天）、基础费用（元/吨）

#### Scenario: 数量规则管理
- **WHEN** 用户配置数量规则
- **THEN** 数量规则持久化到数据库，数量条件和对应的生产周期调整天数，规则仅命中最大条件

### Requirement: 订单模拟模块
系统需根据输入计算订单交付信息：

#### Scenario: 订单模拟计算
- **WHEN** 用户输入钢材品类、订单数量、客户区域、运输方式
- **THEN** 系统计算并返回：
  - 生产周期 = 基础5天 + 数量规则调整 + 品类调整
  - 运输时间 = 运输方式基础时间
  - 总交付时间 = 生产周期 + 运输时间
  - 单吨运输费用 = 运输方式基础费用 + 区域附加费用
  - 总运输费用 = 单吨运输费用 × 订单数量

### Requirement: 规则命中说明
系统需输出详细的规则命中说明：

#### Scenario: 规则命中说明展示
- **WHEN** 完成订单模拟计算
- **THEN** 输出清晰的分段说明，包括：
  - 生产周期计算明细
  - 运输时间和费用明细
  - 总交付时间和总费用

## MODIFIED Requirements

### Requirement: 全局参数配置
基础生产周期：5 天（固定值）

## REMOVED Requirements

### Requirement: N/A
本系统为全新开发，无移除需求

---

## 数据库表设计

### 1. 钢材品类表 steel_category
| 字段名 | 类型 | 说明 |
|--------|------|------|
| id | BIGINT | 主键ID |
| name | VARCHAR(50) | 品类名称 |
| production_days_adjust | INT | 生产周期调整天数 |
| created_at | DATETIME | 创建时间 |
| updated_at | DATETIME | 更新时间 |

### 2. 区域配置表 steel_region
| 字段名 | 类型 | 说明 |
|--------|------|------|
| id | BIGINT | 主键ID |
| name | VARCHAR(50) | 区域名称 |
| extra_cost | DECIMAL(10,2) | 运输附加费用（元/吨） |
| created_at | DATETIME | 创建时间 |
| updated_at | DATETIME | 更新时间 |

### 3. 运输方式表 steel_transport
| 字段名 | 类型 | 说明 |
|--------|------|------|
| id | BIGINT | 主键ID |
| name | VARCHAR(50) | 运输方式名称 |
| base_days | INT | 基础运输时间（天） |
| base_cost | DECIMAL(10,2) | 基础费用（元/吨） |
| created_at | DATETIME | 创建时间 |
| updated_at | DATETIME | 更新时间 |

### 4. 数量规则表 steel_quantity_rule
| 字段名 | 类型 | 说明 |
|--------|------|------|
| id | BIGINT | 主键ID |
| min_quantity | INT | 最小数量条件（吨） |
| production_days_adjust | INT | 生产周期调整天数 |
| created_at | DATETIME | 创建时间 |
| updated_at | DATETIME | 更新时间 |

---

## API 设计

### 规则配置 API

#### 钢材品类
- GET /api/categories - 获取所有品类
- POST /api/categories - 新增品类
- PUT /api/categories/{id} - 修改品类
- DELETE /api/categories/{id} - 删除品类

#### 区域配置
- GET /api/regions - 获取所有区域
- POST /api/regions - 新增区域
- PUT /api/regions/{id} - 修改区域
- DELETE /api/regions/{id} - 删除区域

#### 运输方式
- GET /api/transports - 获取所有运输方式
- POST /api/transports - 新增运输方式
- PUT /api/transports/{id} - 修改运输方式
- DELETE /api/transports/{id} - 删除运输方式

#### 数量规则
- GET /api/quantity-rules - 获取所有数量规则
- POST /api/quantity-rules - 新增数量规则
- PUT /api/quantity-rules/{id} - 修改数量规则
- DELETE /api/quantity-rules/{id} - 删除数量规则

### 订单模拟 API

#### 订单模拟计算
- POST /api/simulation - 根据输入计算交付时间和费用
- 请求参数：categoryId, quantity, regionId, transportId
- 返回：生产周期、运输时间、总交付时间、单吨费用、总费用、规则命中说明
