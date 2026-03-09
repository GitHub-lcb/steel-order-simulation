# Tasks - 钢材订单交付规则模拟系统

## 后端开发任务

- [ ] Task 1: 创建 MySQL 数据库和表结构
  - [ ] 1.1 创建 steel_order_simulation 数据库
  - [ ] 1.2 创建 steel_category 钢材品类表
  - [ ] 1.3 创建 steel_region 区域配置表
  - [ ] 1.4 创建 steel_transport 运输方式表
  - [ ] 1.5 创建 steel_quantity_rule 数量规则表
  - [ ] 1.6 插入初始数据（螺纹钢、热轧卷板；华东、华北、华南；公路、铁路；数量规则）

- [ ] Task 2: 创建 SpringBoot 项目结构
  - [ ] 2.1 创建 pom.xml 依赖配置
  - [ ] 2.2 创建 application.properties 配置
  - [ ] 2.3 创建启动类

- [ ] Task 3: 实现实体类 Entity
  - [ ] 3.1 创建 Category 实体
  - [ ] 3.2 创建 Region 实体
  - [ ] 3.3 创建 Transport 实体
  - [ ] 3.4 创建 QuantityRule 实体

- [ ] Task 4: 实现 Repository 层
  - [ ] 4.1 创建 CategoryRepository
  - [ ] 4.2 创建 RegionRepository
  - [ ] 4.3 创建 TransportRepository
  - [ ] 4.4 创建 QuantityRuleRepository

- [ ] Task 5: 实现 Service 层
  - [ ] 5.1 创建 RuleConfigService 规则配置服务
  - [ ] 5.2 创建 OrderSimulationService 订单模拟服务

- [ ] Task 6: 实现 Controller 层
  - [ ] 6.1 创建 RuleConfigController 规则配置控制器
  - [ ] 6.2 创建 OrderSimulationController 订单模拟控制器

- [ ] Task 7: 配置 CORS 跨域支持

## 前端开发任务

- [ ] Task 8: 创建 Vue 项目结构

- [ ] Task 9: 实现规则配置界面
  - [ ] 9.1 钢材品类配置组件
  - [ ] 9.2 区域配置组件
  - [ ] 9.3 运输方式配置组件
  - [ ] 9.4 数量规则配置组件

- [ ] Task 10: 实现订单模拟界面
  - [ ] 10.1 订单输入表单
  - [ ] 10.2 计算结果展示组件
  - [ ] 10.3 规则命中说明组件

- [ ] Task 11: 整合前后端联调测试

# Task Dependencies
- Task 1 完成后再进行 Task 2-7
- Task 7 完成后可并行进行 Task 8-11
