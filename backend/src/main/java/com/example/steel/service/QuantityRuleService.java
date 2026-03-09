package com.example.steel.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.steel.entity.QuantityRule;
import com.example.steel.mapper.QuantityRuleMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class QuantityRuleService extends ServiceImpl<QuantityRuleMapper, QuantityRule> {
    
    public QuantityRule findApplicableRule(BigDecimal quantity) {
        LambdaQueryWrapper<QuantityRule> wrapper = new LambdaQueryWrapper<>();
        wrapper.le(QuantityRule::getMinQuantity, quantity)
               .orderByDesc(QuantityRule::getPriority)
               .last("LIMIT 1");
        return getOne(wrapper);
    }
}
