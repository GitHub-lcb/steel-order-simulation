CREATE DATABASE IF NOT EXISTS steel_order_simulation DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE steel_order_simulation;

DROP TABLE IF EXISTS steel_category;
CREATE TABLE steel_category (
  id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键 ID',
  name VARCHAR(50) NOT NULL COMMENT '品类名称',
  production_cycle_adjust INT DEFAULT 0 COMMENT '生产周期调整天数',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='钢材品类表';

DROP TABLE IF EXISTS region;
CREATE TABLE region (
  id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键 ID',
  name VARCHAR(50) NOT NULL COMMENT '区域名称',
  additional_fee DECIMAL(10,2) DEFAULT 0 COMMENT '运输附加费用（元/吨）',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='区域配置表';

DROP TABLE IF EXISTS transport_method;
CREATE TABLE transport_method (
  id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键 ID',
  name VARCHAR(50) NOT NULL COMMENT '运输方式名称',
  base_days INT DEFAULT 0 COMMENT '基础运输时间（天）',
  base_fee DECIMAL(10,2) DEFAULT 0 COMMENT '基础费用（元/吨）',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='运输方式表';

DROP TABLE IF EXISTS quantity_rule;
CREATE TABLE quantity_rule (
  id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键 ID',
  min_quantity DECIMAL(10,2) NOT NULL COMMENT '最小数量（吨）',
  production_cycle_adjust INT DEFAULT 0 COMMENT '生产周期调整天数',
  priority INT DEFAULT 0 COMMENT '优先级（数值越大优先级越高）',
  created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='数量规则表';

INSERT INTO steel_category (name, production_cycle_adjust) VALUES 
('螺纹钢', 0),
('热轧卷板', 1);

INSERT INTO region (name, additional_fee) VALUES 
('华东', 0),
('华北', 5),
('华南', 10);

INSERT INTO transport_method (name, base_days, base_fee) VALUES 
('公路', 2, 80),
('铁路', 3, 60);

INSERT INTO quantity_rule (min_quantity, production_cycle_adjust, priority) VALUES 
(300, 2, 1),
(800, 4, 2);
