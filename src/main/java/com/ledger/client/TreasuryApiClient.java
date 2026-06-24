package com.ledger.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/**
 * Client component responsible for interacting with the US Treasury Fiscal Data API.
 * This class abstracts the complexities of URI construction and REST communication
 * to provide a clean interface for exchange rate data retrieval.
 */
@Component
public class TreasuryApiClient {

    private final RestClient restClient;

    /**
     * Constructs the client with a configured RestClient.
     *
     * @param restClientBuilder The Spring RestClient builder for creating the client instance.
     * @param baseUrl           The base URL of the Treasury API, injected from application properties.
     */
    public TreasuryApiClient(RestClient.Builder restClientBuilder,
                             @Value("${treasury.api.base-url}") String baseUrl) {
        this.restClient = restClientBuilder.baseUrl(baseUrl).build();
    }

    /**
     * Retrieves historical exchange rate data from the Treasury API based on currency and date range.
     *
     * @param countryCurrencyDesc The specific currency descriptor (e.g., "Euro Zone-Euro").
     * @param startDate           The start date of the range (inclusive, yyyy-MM-dd).
     * @param endDate             The end date of the range (inclusive, yyyy-MM-dd).
     * @return A {@link TreasuryResponse} containing the requested rate data.
     * @throws org.springframework.web.client.RestClientException if the API request fails.
     */
    public TreasuryResponse getExchangeRates(String countryCurrencyDesc, String startDate, String endDate) {
        // Construct the query filter string dynamically based on input parameters
        String filter = "country_currency_desc:eq:" + countryCurrencyDesc +
                ",record_date:gte:" + startDate +
                ",record_date:lte:" + endDate;

        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .queryParam("filter", filter)
                        .queryParam("sort", "-record_date")
                        .queryParam("fields", "exchange_rate,record_date,country_currency_desc")
                        .build())
                .retrieve()
                .body(TreasuryResponse.class);
    }
}