
package com.baraka.decision_intelligence_platform.decisionInsight;

import com.baraka.decision_intelligence_platform.product.Product;
import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "decision_insights")
public class DecisionInsight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    private String message;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DecisionInsightType type;

    @Column(nullable = false)
    private Instant generatedAt;

    public DecisionInsight() {
    }

    public DecisionInsight(
            Product product,
            String message,
            DecisionInsightType type
    ) {
        this.product = product;
        this.message = message;
        this.type = type;
    }

    public Long getId() {
        return id;
    }

    public Product getProduct() {
        return product;
    }

    public String getMessage() {
        return message;
    }

    public DecisionInsightType getType() {
        return type;
    }

    public Instant getGeneratedAt() {
        return generatedAt;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setType(DecisionInsightType type) {
        this.type = type;
    }
}
