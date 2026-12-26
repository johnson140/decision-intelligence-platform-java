
package com.baraka.decision_intelligence_platform.product;

import com.baraka.decision_intelligence_platform.business.Business;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String name;

    private String category;

    @Column(nullable = false)
    private BigDecimal currentPrice;

    private Integer reorderThreshold;

    @ManyToOne(optional = false)
    @JoinColumn(name = "business_id", nullable = false)
    private Business business;

    public Product() {
    }

    public Product(String name, String category,
                   BigDecimal currentPrice, Integer reorderThreshold,
                   Business business)
    {
        this.name = name;
        this.category = category;
        this.currentPrice = currentPrice;
        this.reorderThreshold = reorderThreshold;
        this.business = business;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public BigDecimal getCurrentPrice() {
        return currentPrice;
    }

    public Integer getReorderThreshold() {
        return reorderThreshold;
    }

    public Business getBusiness() {
        return business;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setCurrentPrice(BigDecimal currentPrice) {
        this.currentPrice = currentPrice;
    }

    public void setReorderThreshold(Integer reorderThreshold) {
        this.reorderThreshold = reorderThreshold;
    }

    public void setBusiness(Business business) {
        this.business = business;
    }
}
