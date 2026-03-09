package com.example.steel.service;

import com.example.steel.dto.OrderSimulationRequest;
import com.example.steel.dto.SimulationResult;
import com.example.steel.entity.QuantityRule;
import com.example.steel.entity.Region;
import com.example.steel.entity.SteelCategory;
import com.example.steel.entity.TransportMethod;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderSimulationService {
    
    @Autowired
    private SteelCategoryService steelCategoryService;
    
    @Autowired
    private RegionService regionService;
    
    @Autowired
    private TransportMethodService transportMethodService;
    
    @Autowired
    private QuantityRuleService quantityRuleService;
    
    private static final int BASE_PRODUCTION_CYCLE = 5;
    
    public SimulationResult simulate(OrderSimulationRequest request) {
        SteelCategory category = steelCategoryService.getById(request.getCategoryId());
        Region region = regionService.getById(request.getRegionId());
        TransportMethod transportMethod = transportMethodService.getById(request.getTransportMethodId());
        QuantityRule quantityRule = quantityRuleService.findApplicableRule(request.getQuantity());
        
        SimulationResult result = new SimulationResult();
        SimulationResult.RuleExplanation explanation = new SimulationResult.RuleExplanation();
        
        List<String> productionCycleExplanations = new ArrayList<>();
        List<String> transportExplanations = new ArrayList<>();
        
        int productionCycle = BASE_PRODUCTION_CYCLE;
        productionCycleExplanations.add("基础 " + BASE_PRODUCTION_CYCLE + " 天");
        
        if (quantityRule != null) {
            productionCycle += quantityRule.getProductionCycleAdjust();
            productionCycleExplanations.add("数量 ≥" + quantityRule.getMinQuantity() + " 吨：+" + 
                quantityRule.getProductionCycleAdjust() + " 天");
        }
        
        if (category != null && category.getProductionCycleAdjust() != null && category.getProductionCycleAdjust() != 0) {
            productionCycle += category.getProductionCycleAdjust();
            productionCycleExplanations.add("品类调整：" + (category.getProductionCycleAdjust() > 0 ? "+" : "") + 
                category.getProductionCycleAdjust() + " 天");
        }
        
        result.setProductionCycle(productionCycle);
        
        int transportDays = transportMethod.getBaseDays();
        transportExplanations.add(transportMethod.getName() + "运输：" + transportDays + " 天");
        
        BigDecimal transportFeePerTon = transportMethod.getBaseFee();
        transportExplanations.add("基础运费：" + transportFeePerTon + " 元/吨");
        
        if (region != null && region.getAdditionalFee() != null && region.getAdditionalFee().compareTo(BigDecimal.ZERO) > 0) {
            transportFeePerTon = transportFeePerTon.add(region.getAdditionalFee());
            transportExplanations.add("区域附加费用：+" + region.getAdditionalFee() + " 元/吨");
        }
        
        result.setTransportDays(transportDays);
        result.setTotalDeliveryDays(productionCycle + transportDays);
        result.setTransportFeePerTon(transportFeePerTon);
        result.setTotalTransportFee(transportFeePerTon.multiply(request.getQuantity()));
        
        explanation.setProductionCycle(productionCycleExplanations);
        explanation.setTransport(transportExplanations);
        result.setRuleExplanation(explanation);
        
        return result;
    }
}
