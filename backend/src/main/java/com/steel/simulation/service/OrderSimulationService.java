package com.steel.simulation.service;

import com.steel.simulation.entity.Category;
import com.steel.simulation.entity.QuantityRule;
import com.steel.simulation.entity.Region;
import com.steel.simulation.entity.Transport;
import com.steel.simulation.repository.CategoryRepository;
import com.steel.simulation.repository.QuantityRuleRepository;
import com.steel.simulation.repository.RegionRepository;
import com.steel.simulation.repository.TransportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class OrderSimulationService {

    private static final int BASE_PRODUCTION_DAYS = 5;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private RegionRepository regionRepository;

    @Autowired
    private TransportRepository transportRepository;

    @Autowired
    private QuantityRuleRepository quantityRuleRepository;

    public Map<String, Object> simulate(Long categoryId, Integer quantity, Long regionId, Long transportId) {
        Map<String, Object> result = new HashMap<>();
        StringBuilder ruleExplanation = new StringBuilder();

        Category category = categoryRepository.findById(categoryId).orElse(null);
        Region region = regionRepository.findById(regionId).orElse(null);
        Transport transport = transportRepository.findById(transportId).orElse(null);
        Optional<QuantityRule> quantityRuleOpt = quantityRuleRepository.findByQuantityCondition(quantity);

        int productionDays = BASE_PRODUCTION_DAYS;
        int categoryAdjust = category != null ? category.getProductionCycleAdjust() : 0;
        int quantityAdjust = quantityRuleOpt.map(QuantityRule::getProductionDaysAdjust).orElse(0);

        productionDays += categoryAdjust + quantityAdjust;

        int transportDays = transport != null ? transport.getBaseDays() : 0;
        int totalDeliveryDays = productionDays + transportDays;

        BigDecimal perTonCost = BigDecimal.ZERO;
        if (transport != null) {
            perTonCost = perTonCost.add(transport.getBaseCost());
        }
        if (region != null) {
            perTonCost = perTonCost.add(region.getExtraCost());
        }

        BigDecimal totalCost = perTonCost.multiply(BigDecimal.valueOf(quantity));

        ruleExplanation.append("生产周期：\n");
        ruleExplanation.append("基础 ").append(BASE_PRODUCTION_DAYS).append(" 天\n");
        if (quantityRuleOpt.isPresent()) {
            QuantityRule rule = quantityRuleOpt.get();
            ruleExplanation.append("数量 ≥").append(rule.getMinQuantity()).append(" 吨：+").append(rule.getProductionDaysAdjust()).append(" 天\n");
        }
        if (categoryAdjust != 0) {
            ruleExplanation.append("品类调整：").append(categoryAdjust > 0 ? "+" : "").append(categoryAdjust).append(" 天\n");
        }
        ruleExplanation.append("生产周期：").append(productionDays).append(" 天\n\n");

        ruleExplanation.append("运输：\n");
        if (transport != null) {
            ruleExplanation.append(transport.getName()).append("运输：").append(transport.getBaseDays()).append(" 天\n");
        }
        if (region != null && region.getExtraCost().compareTo(BigDecimal.ZERO) > 0) {
            ruleExplanation.append("区域附加费用：+").append(region.getExtraCost()).append(" 元/吨\n");
        }

        ruleExplanation.append("\n总交付时间：").append(totalDeliveryDays).append(" 天\n");
        ruleExplanation.append("运输费用：").append(perTonCost).append(" 元/吨");

        result.put("productionDays", productionDays);
        result.put("transportDays", transportDays);
        result.put("totalDeliveryDays", totalDeliveryDays);
        result.put("perTonCost", perTonCost);
        result.put("totalCost", totalCost);
        result.put("ruleExplanation", ruleExplanation.toString());

        return result;
    }
}
