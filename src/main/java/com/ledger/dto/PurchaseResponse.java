package com.ledger.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Data Transfer Object (DTO) representing the final response for a purchase transaction inquiry.
 * This record aggregates the original transaction details with the calculated currency conversion results.
 *
 * @param id              The unique identifier of the transaction.
 * @param description     A summary description of the purchase.
 * @param transactionDate The date the transaction occurred.
 * @param amountUsd       The original transaction amount in USD.
 * @param convertedAmount The calculated amount after applying the external exchange rate.
 * @param currencyCode    The target currency description used for the conversion.
 */
public record PurchaseResponse(
        UUID id,
        String description,
        LocalDate transactionDate,
        BigDecimal amountUsd,
        BigDecimal convertedAmount,
        String currencyCode
) {}