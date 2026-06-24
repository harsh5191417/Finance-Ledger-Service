package com.ledger.controller;

import com.ledger.dto.PurchaseRequest;
import com.ledger.entity.PurchaseTransaction;
import com.ledger.dto.PurchaseResponse;
import com.ledger.service.PurchaseService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

/**
 * REST Controller for managing financial purchase transactions.
 * Provides endpoints for creating new transactions and retrieving
 * transaction details with real-time currency conversion.
 */
@RestController
@RequestMapping("/api/purchases")
public class PurchaseController {

    private final PurchaseService purchaseService;

    /**
     * Constructs the controller with the required business service.
     *
     * @param purchaseService The service layer responsible for transaction logic.
     */
    public PurchaseController(PurchaseService purchaseService) {
        this.purchaseService = purchaseService;
    }

    /**
     * Creates a new purchase transaction and persists it to the database.
     *
     * @param request The validated transaction details.
     * @return A {@link ResponseEntity} containing the saved {@link PurchaseTransaction}.
     */
    @PostMapping
    public ResponseEntity<PurchaseTransaction> createPurchase(@Valid @RequestBody PurchaseRequest request) {
        PurchaseTransaction savedTransaction = purchaseService.savePurchase(request);
        return ResponseEntity.ok(savedTransaction);
    }

    /**
     * Retrieves a purchase transaction by ID and converts the amount to the requested currency.
     *
     * @param id           The unique identifier of the transaction.
     * @param currencyCode The target currency code for conversion (e.g., "Euro Zone-Euro").
     * @return A {@link ResponseEntity} containing the {@link PurchaseResponse} with converted values.
     */
    @GetMapping("/{id}")
    public ResponseEntity<PurchaseResponse> getConvertedPurchase(
            @PathVariable UUID id,
            @RequestParam String currencyCode) {
        return ResponseEntity.ok(purchaseService.getConvertedPurchase(id, currencyCode));
    }
}