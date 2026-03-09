package com.example.steel.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("transport_method")
public class TransportMethod {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String name;
    private Integer baseDays;
    private BigDecimal baseFee;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
