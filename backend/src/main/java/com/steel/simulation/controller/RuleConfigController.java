package com.steel.simulation.controller;

import com.steel.simulation.entity.Category;
import com.steel.simulation.entity.QuantityRule;
import com.steel.simulation.entity.Region;
import com.steel.simulation.entity.Transport;
import com.steel.simulation.service.RuleConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class RuleConfigController {

    @Autowired
    private RuleConfigService ruleConfigService;

    @GetMapping("/categories")
    public List<Category> getAllCategories() {
        return ruleConfigService.getAllCategories();
    }

    @PostMapping("/categories")
    public Category createCategory(@RequestBody Category category) {
        return ruleConfigService.saveCategory(category);
    }

    @PutMapping("/categories/{id}")
    public Category updateCategory(@PathVariable Long id, @RequestBody Category category) {
        category.setId(id);
        return ruleConfigService.saveCategory(category);
    }

    @DeleteMapping("/categories/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Long id) {
        ruleConfigService.deleteCategory(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/regions")
    public List<Region> getAllRegions() {
        return ruleConfigService.getAllRegions();
    }

    @PostMapping("/regions")
    public Region createRegion(@RequestBody Region region) {
        return ruleConfigService.saveRegion(region);
    }

    @PutMapping("/regions/{id}")
    public Region updateRegion(@PathVariable Long id, @RequestBody Region region) {
        region.setId(id);
        return ruleConfigService.saveRegion(region);
    }

    @DeleteMapping("/regions/{id}")
    public ResponseEntity<?> deleteRegion(@PathVariable Long id) {
        ruleConfigService.deleteRegion(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/transports")
    public List<Transport> getAllTransports() {
        return ruleConfigService.getAllTransports();
    }

    @PostMapping("/transports")
    public Transport createTransport(@RequestBody Transport transport) {
        return ruleConfigService.saveTransport(transport);
    }

    @PutMapping("/transports/{id}")
    public Transport updateTransport(@PathVariable Long id, @RequestBody Transport transport) {
        transport.setId(id);
        return ruleConfigService.saveTransport(transport);
    }

    @DeleteMapping("/transports/{id}")
    public ResponseEntity<?> deleteTransport(@PathVariable Long id) {
        ruleConfigService.deleteTransport(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/quantity-rules")
    public List<QuantityRule> getAllQuantityRules() {
        return ruleConfigService.getAllQuantityRules();
    }

    @PostMapping("/quantity-rules")
    public QuantityRule createQuantityRule(@RequestBody QuantityRule rule) {
        return ruleConfigService.saveQuantityRule(rule);
    }

    @PutMapping("/quantity-rules/{id}")
    public QuantityRule updateQuantityRule(@PathVariable Long id, @RequestBody QuantityRule rule) {
        rule.setId(id);
        return ruleConfigService.saveQuantityRule(rule);
    }

    @DeleteMapping("/quantity-rules/{id}")
    public ResponseEntity<?> deleteQuantityRule(@PathVariable Long id) {
        ruleConfigService.deleteQuantityRule(id);
        return ResponseEntity.ok().build();
    }
}
