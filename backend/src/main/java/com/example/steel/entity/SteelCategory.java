package com.example.steel.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("steel_category")
public class SteelCategory {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String name;
    private Integer productionCycleAdjust;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
