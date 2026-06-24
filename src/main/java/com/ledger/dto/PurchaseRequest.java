package com.ledger.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Data Transfer Object (DTO) representing a request to create a new purchase transaction.
 * Uses Jakarta Bean Validation annotations to enforce data integrity at the API boundary.
 * * @param description      A brief summary of the purchase (max 50 characters).
 * @param transactionDate  The date the transaction occurred; must be in the past or present.
 * @param amountUsd        The transaction amount in USD; must be at least 0.01.
 */
public record PurchaseRequest(
        @NotBlank(message = "Description is required")
        @Size(max = 50, message = "Description must not exceed 50 characters")
        String description,

        @NotNull(message = "Transaction date is required")
        @PastOrPresent(message = "Transaction date must be in the past or present")
        LocalDate transactionDate,

        @NotNull(message = "Amount is required")
        @DecimalMin(value = "0.01", message = "Amount must be a positive value")
        BigDecimal amountUsd
) {}