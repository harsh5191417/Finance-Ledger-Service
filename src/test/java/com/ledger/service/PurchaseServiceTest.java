package com.ledger.service;

import com.ledger.client.TreasuryApiClient;
import com.ledger.client.TreasuryResponse;
import com.ledger.entity.PurchaseTransaction;
import com.ledger.repository.PurchaseTransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

/**
 * Unit tests for {@link PurchaseService}.
 * Validates core business logic, including transaction retrieval and
 * currency conversion calculations, using Mockito to isolate the service.
 */
@ExtendWith(MockitoExtension.class)
public class PurchaseServiceTest {

    @Mock
    private PurchaseTransactionRepository repository;

    @Mock
    private TreasuryApiClient treasuryClient;

    private PurchaseService purchaseService;

    /**
     * Initializes the service with mocked dependencies before each test execution.
     */
    @BeforeEach
    void setUp() {
        purchaseService = new PurchaseService(repository, treasuryClient, 6);
    }

    /**
     * Verifies that the service correctly retrieves a transaction and applies
     * the exchange rate obtained from the Treasury API.
     */
    @Test
    void shouldConvertPurchaseCorrectly() {
        // Arrange: Prepare mock data and behaviors
        UUID id = UUID.randomUUID();
        PurchaseTransaction transaction = new PurchaseTransaction("Laptop", LocalDate.now(), new BigDecimal("100.00"));

        when(repository.findById(id)).thenReturn(Optional.of(transaction));

        TreasuryResponse.RateData rateData = new TreasuryResponse.RateData("1.25", "2026-06-20", "Euro Zone-Euro");
        TreasuryResponse mockResponse = new TreasuryResponse(Collections.singletonList(rateData));

        when(treasuryClient.getExchangeRates(eq("Euro Zone-Euro"), anyString(), anyString()))
                .thenReturn(mockResponse);

        var result = purchaseService.getConvertedPurchase(id, "Euro Zone-Euro");

        assertThat(result.convertedAmount()).isEqualByComparingTo("125.00");
        assertThat(result.currencyCode()).isEqualTo("Euro Zone-Euro");
    }
}