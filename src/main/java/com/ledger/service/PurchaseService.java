package com.ledger.service;

import com.ledger.client.TreasuryApiClient;
import com.ledger.client.TreasuryResponse;
import com.ledger.config.AppConstants;
import com.ledger.dto.PurchaseRequest;
import com.ledger.dto.PurchaseResponse;
import com.ledger.entity.PurchaseTransaction;
import com.ledger.repository.PurchaseTransactionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.UUID;

/**
 * Service layer responsible for managing purchase transactions and integrating
 * with the external Treasury API for currency conversion logic.
 */
@Service
public class PurchaseService {

    private static final Logger log = LoggerFactory.getLogger(PurchaseService.class);

    private final PurchaseTransactionRepository repository;
    private final TreasuryApiClient treasuryClient;
    private final int lookbackMonths;

    /**
     * Constructs the service with required dependencies.
     *
     * @param repository     JPA repository for transaction persistence.
     * @param treasuryClient Client for external Treasury API communication.
     * @param lookbackMonths Configured window for historical rate lookup.
     */
    public PurchaseService(PurchaseTransactionRepository repository,
                           TreasuryApiClient treasuryClient,
                           @Value("${treasury.api.lookback-months}") int lookbackMonths) {
        this.repository = repository;
        this.treasuryClient = treasuryClient;
        this.lookbackMonths = lookbackMonths;
    }

    /**
     * Persists a new purchase transaction to the database.
     *
     * @param request Validated transaction request details.
     * @return The saved {@link PurchaseTransaction} entity.
     */
    @Transactional
    public PurchaseTransaction savePurchase(PurchaseRequest request) {
        log.info("Saving new purchase: {}", request.description());
        return repository.save(new PurchaseTransaction(
                request.description(),
                request.transactionDate(),
                request.amountUsd()
        ));
    }

    /**
     * Retrieves a transaction by ID and calculates its converted value using historical exchange rates.
     *
     * @param id                  Unique identifier of the transaction.
     * @param countryCurrencyDesc The target currency descriptor.
     * @return A {@link PurchaseResponse} containing the transaction and conversion result.
     * @throws RuntimeException if the transaction is not found or conversion data is unavailable.
     */
    public PurchaseResponse getConvertedPurchase(UUID id, String countryCurrencyDesc) {
        log.debug("Attempting to retrieve and convert transaction ID: {}", id);

        PurchaseTransaction transaction = repository.findById(id)
                .orElseThrow(() -> {
                    log.error("Transaction lookup failed for ID: {}", id);
                    return new RuntimeException(AppConstants.ERROR_TRANSACTION_NOT_FOUND);
                });

        TreasuryResponse response = treasuryClient.getExchangeRates(
                countryCurrencyDesc,
                transaction.getTransactionDate().minusMonths(lookbackMonths).toString(),
                transaction.getTransactionDate().toString()
        );

        if (response == null || response.data() == null || response.data().isEmpty()) {
            log.warn("Treasury API returned no data for currency: {} in window", countryCurrencyDesc);
            throw new RuntimeException(AppConstants.ERROR_CONVERSION_UNAVAILABLE);
        }

        BigDecimal exchangeRate = new BigDecimal(response.data().get(0).exchangeRate());
        BigDecimal converted = transaction.getAmountUsd().multiply(exchangeRate).setScale(2, RoundingMode.HALF_UP);

        log.info("Successfully converted transaction {} to {}", id, countryCurrencyDesc);
        return new PurchaseResponse(
                transaction.getId(),
                transaction.getDescription(),
                transaction.getTransactionDate(),
                transaction.getAmountUsd(),
                converted,
                countryCurrencyDesc
        );
    }
}