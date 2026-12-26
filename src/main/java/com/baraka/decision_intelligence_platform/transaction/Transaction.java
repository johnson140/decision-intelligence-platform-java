
package com.baraka.decision_intelligence_platform.transaction;

import com.baraka.decision_intelligence_platform.business.Business;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "business_id", nullable = false)
    private Business business;

    @Column(nullable = false)
    private Instant transactionDate;

    @Column(nullable = false)
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentMethod paymentMethod;


    public enum PaymentMethod {
        CASH,
        MOBILE_MONEY,
        BANK
    }



    public Transaction() {
    }

    public Transaction(Business business, Instant transactionDate,
                       BigDecimal totalAmount, PaymentMethod paymentMethod) {
        this.business = business;
        this.transactionDate = transactionDate;
        this.totalAmount = totalAmount;
        this.paymentMethod = paymentMethod;
    }

    public Long getId() {
        return id;
    }

    public Business getBusiness() {
        return business;
    }

    public Instant getTransactionDate() {
        return transactionDate;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }
}
