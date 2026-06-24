package com.ledger.config;

/**
 * Centralized constant repository for the application.
 * This class serves as a single source of truth for error messages,
 * date formats, and other shared configuration strings, improving
 * maintainability and reducing the risk of "magic string" errors.
 */
public final class AppConstants {

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    private AppConstants() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    /**
     * Error message displayed when a requested transaction ID does not exist in the database.
     */
    public static final String ERROR_TRANSACTION_NOT_FOUND = "Transaction not found";

    /**
     * Error message displayed when external API returns no valid data for a conversion request.
     */
    public static final String ERROR_CONVERSION_UNAVAILABLE = "Conversion rate unavailable";

    /**
     * Standard date format used for API requests and response processing.
     */
    public static final String API_DATE_FORMAT = "yyyy-MM-dd";
}