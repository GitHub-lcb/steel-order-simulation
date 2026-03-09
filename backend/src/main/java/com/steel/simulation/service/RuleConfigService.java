package com.steel.simulation.service;

import com.steel.simulation.entity.Category;
import com.steel.simulation.entity.QuantityRule;
import com.steel.simulation.entity.Region;
import com.steel.simulation.entity.Transport;
import com.steel.simulation.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RuleConfigService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private RegionRepository regionRepository;

    @Autowired
    private TransportRepository transportRepository;

    @Autowired
    private QuantityRuleRepository quantityRuleRepository;

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Transactional
    public Category saveCategory(Category category) {
        return categoryRepository.save(category);
    }

    @Transactional
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }

    public List<Region> getAllRegions() {
        return regionRepository.findAll();
    }

    @Transactional
    public Region saveRegion(Region region) {
        return regionRepository.save(region);
    }

    @Transactional
    public void deleteRegion(Long id) {
        regionRepository.deleteById(id);
    }

    public List<Transport> getAllTransports() {
        return transportRepository.findAll();
    }

    @Transactional
    public Transport saveTransport(Transport transport) {
        return transportRepository.save(transport);
    }

    @Transactional
    public void deleteTransport(Long id) {
        transportRepository.deleteById(id);
    }

    public List<QuantityRule> getAllQuantityRules() {
        return quantityRuleRepository.findAllOrderByMinQuantityDesc();
    }

    @Transactional
    public QuantityRule saveQuantityRule(QuantityRule rule) {
        return quantityRuleRepository.save(rule);
    }

    @Transactional
    public void deleteQuantityRule(Long id) {
        quantityRuleRepository.deleteById(id);
    }
}
