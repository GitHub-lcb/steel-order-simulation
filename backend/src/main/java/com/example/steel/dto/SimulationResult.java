package com.example.steel.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class SimulationResult {
    private Integer productionCycle;
    private Integer transportDays;
    private Integer totalDeliveryDays;
    private BigDecimal transportFeePerTon;
    private BigDecimal totalTransportFee;
    private RuleExplanation ruleExplanation;
    
    @Data
    public static class RuleExplanation {
        private List<String> productionCycle;
        private List<String> transport;
    }
}
