package com.steel.simulation.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "steel_quantity_rule")
public class QuantityRule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "min_quantity", nullable = false)
    private Integer minQuantity;

    @Column(name = "production_days_adjust")
    private Integer productionDaysAdjust = 0;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Integer getMinQuantity() { return minQuantity; }
    public void setMinQuantity(Integer minQuantity) { this.minQuantity = minQuantity; }
    public Integer getProductionDaysAdjust() { return productionDaysAdjust; }
    public void setProductionDaysAdjust(Integer productionDaysAdjust) { this.productionDaysAdjust = productionDaysAdjust; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
