package com.example.steel.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("region")
public class Region {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String name;
    private BigDecimal additionalFee;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
