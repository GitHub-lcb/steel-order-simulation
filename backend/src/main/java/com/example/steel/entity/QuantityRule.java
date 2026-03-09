package com.example.steel.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("quantity_rule")
public class QuantityRule {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private BigDecimal minQuantity;
    private Integer productionCycleAdjust;
    private Integer priority;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
