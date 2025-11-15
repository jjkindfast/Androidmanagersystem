# 仓库管理系统设计文档

## 概述

本系统旨在为中小企业提供一套完整的Android移动端仓库管理解决方案。通过该应用，仓库管理员可以方便地进行商品入库、出库、库存查询、库存预警等操作，提高仓库管理效率，减少人为错误。

## 架构

本系统采用经典的Android应用架构，遵循关注点分离原则，使用以下分层结构：

1. **表现层（Presentation Layer）**：负责用户界面展示和用户交互处理，主要由Activity和Fragment组成。
2. **数据层（Data Layer）**：负责数据的持久化存储和访问，使用Room数据库作为本地数据存储方案。
3. **业务逻辑层（Business Logic Layer）**：处理应用的核心业务逻辑，包括库存计算、预警判断、财务计算等。
4. **网络层（Network Layer）**：负责与云端服务器进行数据同步，使用Retrofit作为网络请求框架。
5. **安全层（Security Layer）**：负责用户认证和数据加密等安全相关功能。

各层之间通过定义良好的接口进行通信，降低耦合度，提高可维护性。

## 组件与接口

### 1. Activity组件
- `LoginActivity`：用户登录界面
- `RegisterActivity`：用户注册界面
- `MainActivity`：应用主界面，提供功能导航入口
- `ProductListActivity`：商品列表界面，展示所有商品信息
- `ProductDetailActivity`：商品详情界面，展示商品详细信息并提供编辑功能
- `InboundListActivity`：入库记录列表界面
- `InboundDetailActivity`：入库详情界面，支持创建和编辑入库单
- `OutboundListActivity`：出库记录列表界面
- `OutboundDetailActivity`：出库详情界面，支持创建和编辑出库单
- `InventoryActivity`：库存查询界面，展示实时库存信息
- `StocktakeListActivity`：库存盘点列表界面
- `StocktakeDetailActivity`：库存盘点详情界面
- `FinanceActivity`：财务统计界面，展示盈利统计信息
- `StatisticsActivity`：数据统计界面，展示各类统计图表
- `SettingsActivity`：系统设置界面，包括库存预警阈值设置等

### 2. 数据访问接口
- `UserDao`：用户数据访问接口，提供用户信息的增删改查操作
- `ProductDao`：商品数据访问接口，提供商品的增删改查操作
- `InboundDao`：入库记录数据访问接口，提供入库记录的增删改查操作
- `OutboundDao`：出库记录数据访问接口，提供出库记录的增删改查操作
- `InventoryDao`：库存数据访问接口，提供库存查询和统计功能
- `StocktakeDao`：库存盘点数据访问接口，提供盘点记录的增删改查操作

### 3. Repository类
- `UserRepository`：用户数据仓库，封装用户认证相关的业务逻辑
- `ProductRepository`：商品数据仓库，封装商品相关的业务逻辑
- `InboundRepository`：入库数据仓库，封装入库相关的业务逻辑
- `OutboundRepository`：出库数据仓库，封装出库相关的业务逻辑
- `InventoryRepository`：库存数据仓库，封装库存相关的业务逻辑
- `StocktakeRepository`：库存盘点数据仓库，封装库存盘点相关的业务逻辑
- `FinanceRepository`：财务数据仓库，封装财务统计相关的业务逻辑
- `StatisticsRepository`：统计数据仓库，封装数据统计相关的业务逻辑

### 4. ViewModel类
- `UserViewModel`：为用户认证界面提供数据支持
- `ProductViewModel`：为商品相关界面提供数据支持
- `InboundViewModel`：为入库相关界面提供数据支持
- `OutboundViewModel`：为出库相关界面提供数据支持
- `InventoryViewModel`：为库存相关界面提供数据支持
- `StocktakeViewModel`：为库存盘点界面提供数据支持
- `FinanceViewModel`：为财务统计界面提供数据支持
- `StatisticsViewModel`：为数据统计界面提供数据支持

## 数据模型

### 1. 用户表（User）
| 字段名 | 类型 | 描述 |
|--------|------|------|
| id | Long | 用户唯一标识符（主键） |
| username | String | 用户名 |
| password | String | 密码（加密存储） |
| createdAt | Long | 注册时间（时间戳） |

### 2. 商品表（Product）
| 字段名 | 类型 | 描述 |
|--------|------|------|
| id | Long | 商品唯一标识符（主键） |
| name | String | 商品名称 |
| code | String | 商品编码 |
| specification | String | 商品规格 |
| unit | String | 商品单位 |
| category | String | 商品分类 |
| purchasePrice | Double | 入库价格 |
| sellingPrice | Double | 出库价格 |
| warningThreshold | Int | 库存预警阈值 |

### 3. 入库记录表（Inbound）
| 字段名 | 类型 | 描述 |
|--------|------|------|
| id | Long | 入库记录唯一标识符（主键） |
| productId | Long | 商品ID（外键） |
| date | Long | 入库日期（时间戳） |
| supplier | String | 供应商 |
| quantity | Int | 入库数量 |
| price | Double | 入库单价 |
| status | Int | 状态（0-未确认，1-已确认） |

### 4. 出库记录表（Outbound）
| 字段名 | 类型 | 描述 |
|--------|------|------|
| id | Long | 出库记录唯一标识符（主键） |
| productId | Long | 商品ID（外键） |
| date | Long | 出库日期（时间戳） |
| recipient | String | 领料人 |
| quantity | Int | 出库数量 |
| price | Double | 出库单价 |
| status | Int | 状态（0-未确认，1-已确认） |

### 5. 库存表（Inventory）
| 字段名 | 类型 | 描述 |
|--------|------|------|
| productId | Long | 商品ID（主键，外键） |
| quantity | Int | 当前库存数量 |

### 6. 库存盘点表（Stocktake）
| 字段名 | 类型 | 描述 |
|--------|------|------|
| id | Long | 盘点记录唯一标识符（主键） |
| productId | Long | 商品ID（外键） |
| date | Long | 盘点日期（时间戳） |
| systemQuantity | Int | 系统库存数量 |
| actualQuantity | Int | 实际盘点数量 |
| difference | Int | 差异数量（实际-系统） |
| status | Int | 状态（0-未确认，1-已确认） |

## 错误处理

1. **数据验证**：在数据提交前进行验证，如检查必填字段是否为空、数值是否合法等。
2. **异常捕获**：在网络请求、数据库操作等可能出错的地方使用try-catch语句捕获异常。
3. **用户提示**：对于用户操作错误或系统异常，通过Toast或对话框向用户显示友好的错误信息。
4. **数据回滚**：在涉及多个数据表操作的事务中，如入库确认操作失败，则回滚所有相关更改。
5. **安全处理**：对用户密码进行加密存储，防止数据泄露。

## 测试策略

1. **单元测试**：
   - 对Repository类中的业务逻辑进行单元测试
   - 对数据模型的序列化/反序列化进行测试
   - 对工具类方法进行测试
   - 对用户认证逻辑进行测试
   - 对财务计算逻辑进行测试

2. **集成测试**：
   - 测试数据库操作的正确性，包括增删改查功能
   - 测试ViewModel与Repository之间的数据传递
   - 测试用户认证流程的正确性
   - 测试财务统计功能的正确性

3. **UI测试**：
   - 测试主要界面的布局和基本交互功能
   - 测试用户操作流程，如添加商品、创建入库单等
   - 测试用户登录注册流程
   - 测试财务统计界面的展示功能

4. **网络测试**：
   - 测试数据同步功能的正确性
   - 测试在网络异常情况下的处理机制

5. **安全测试**：
   - 测试用户密码的加密存储
   - 测试未授权访问的防护机制