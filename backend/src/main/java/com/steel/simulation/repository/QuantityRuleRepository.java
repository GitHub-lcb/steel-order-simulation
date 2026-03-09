package com.steel.simulation.repository;

import com.steel.simulation.entity.QuantityRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuantityRuleRepository extends JpaRepository<QuantityRule, Long> {
    
    @Query("SELECT r FROM QuantityRule r ORDER BY r.minQuantity DESC")
    List<QuantityRule> findAllOrderByMinQuantityDesc();
    
    @Query(value = "SELECT * FROM steel_quantity_rule WHERE min_quantity <= :quantity ORDER BY min_quantity DESC LIMIT 1", nativeQuery = true)
    Optional<QuantityRule> findByQuantityCondition(Integer quantity);
}
