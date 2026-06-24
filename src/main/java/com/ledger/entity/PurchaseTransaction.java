package com.ledger.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Domain entity representing a financial purchase transaction stored in the database.
 * This class uses Jakarta Persistence (JPA) annotations to define the table schema
 * and Bean Validation to ensure data integrity at the persistence level.
 */
@Entity
@Table(name = "purchase_transactions")
public class PurchaseTransaction {

    /**
     * Unique identifier for the transaction, automatically generated as a UUID.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    /**
     * Description of the purchase item or service.
     */
    @NotBlank(message = "Description is required")
    @Size(max = 50, message = "Description must not exceed 50 characters")
    @Column(nullable = false, length = 50)
    private String description;

    /**
     * The date on which the transaction occurred.
     */
    @NotNull(message = "Transaction date is required")
    @PastOrPresent(message = "Transaction date must be in the past or present")
    @Column(nullable = false)
    private LocalDate transactionDate;

    /**
     * The transaction amount in USD, with high precision for financial accuracy.
     */
    @NotNull(message = "Amount is required")
    @DecimalMin(value = "0.01", message = "Purchase amount must be a positive value")
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amountUsd;

    /**
     * Protected no-args constructor required by JPA specifications.
     */
    protected PurchaseTransaction() {}

    /**
     * Constructs a new PurchaseTransaction with mandatory fields.
     *
     * @param description     Brief summary of the purchase.
     * @param transactionDate The date of the transaction.
     * @param amountUsd       The purchase amount in USD.
     */
    public PurchaseTransaction(String description, LocalDate transactionDate, BigDecimal amountUsd) {
        this.description = description;
        this.transactionDate = transactionDate;
        this.amountUsd = amountUsd;
    }

    public UUID getId() { return id; }
    public String getDescription() { return description; }
    public LocalDate getTransactionDate() { return transactionDate; }
    public BigDecimal getAmountUsd() { return amountUsd; }
}