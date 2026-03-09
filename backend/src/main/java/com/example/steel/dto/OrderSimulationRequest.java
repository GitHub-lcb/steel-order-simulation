package com.example.steel.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
public class OrderSimulationRequest {
    @NotNull(message = "品类 ID 不能为空")
    private Integer categoryId;
    
    @NotNull(message = "订单数量不能为空")
    private BigDecimal quantity;
    
    @NotNull(message = "区域 ID 不能为空")
    private Integer regionId;
    
    @NotNull(message = "运输方式 ID 不能为空")
    private Integer transportMethodId;
}
