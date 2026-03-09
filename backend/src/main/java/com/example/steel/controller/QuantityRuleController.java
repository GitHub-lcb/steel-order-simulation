package com.example.steel.controller;

import com.example.steel.common.Result;
import com.example.steel.entity.QuantityRule;
import com.example.steel.service.QuantityRuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quantity-rules")
public class QuantityRuleController {
    
    @Autowired
    private QuantityRuleService quantityRuleService;
    
    @GetMapping
    public Result<List<QuantityRule>> list() {
        return Result.success(quantityRuleService.list());
    }
    
    @GetMapping("/{id}")
    public Result<QuantityRule> getById(@PathVariable Integer id) {
        return Result.success(quantityRuleService.getById(id));
    }
    
    @PostMapping
    public Result<Boolean> save(@RequestBody QuantityRule rule) {
        return Result.success(quantityRuleService.save(rule));
    }
    
    @PutMapping("/{id}")
    public Result<Boolean> update(@PathVariable Integer id, @RequestBody QuantityRule rule) {
        rule.setId(id);
        return Result.success(quantityRuleService.updateById(rule));
    }
    
    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Integer id) {
        return Result.success(quantityRuleService.removeById(id));
    }
}
