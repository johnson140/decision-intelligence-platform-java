package com.baraka.decision_intelligence_platform.transaction;

import com.baraka.decision_intelligence_platform.product.Product;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name="transaction_items")
public class TransactionItem {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    private int quantity;

    private BigDecimal unitPriceAtSale;

    @ManyToOne
    @JoinColumn(name="product_id",  nullable=false)
    private Product product;

    @ManyToOne
    @JoinColumn(name="transaction_id", nullable=false)
    private Transaction transaction;

    public TransactionItem() {}

    public TransactionItem(int quantity, BigDecimal unitPriceAtSale, Product product, Transaction transaction) {
        this.quantity = quantity;
        this.unitPriceAtSale = unitPriceAtSale;
        this.product = product;
        this.transaction = transaction;
    }

    public Long getId() {
        return id;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPriceAtSale() {
        return unitPriceAtSale;
    }

    public Product getProduct() {
        return product;
    }

    public Transaction getTransaction() {
        return transaction;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setTransaction(Transaction transaction) {
        this.transaction = transaction;
    }
}
