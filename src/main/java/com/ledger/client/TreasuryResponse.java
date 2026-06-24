package com.ledger.client;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Data Transfer Object (DTO) representing the structured response from the US Treasury Fiscal Data API.
 * Uses Java Records for immutable data modeling and efficient serialization/deserialization.
 * * @param data A list of {@link RateData} objects containing the specific exchange rate records.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record TreasuryResponse(
        @JsonProperty("data")
        List<RateData> data
) {
    /**
     * Inner record representing an individual exchange rate entry.
     * * @param exchangeRate          The numeric exchange rate as a string.
     * @param recordDate            The date the exchange rate was recorded (yyyy-MM-dd).
     * @param countryCurrencyDesc   The description of the currency/region.
     */
    public record RateData(
            @JsonProperty("exchange_rate")
            String exchangeRate,
            @JsonProperty("record_date")
            String recordDate,
            @JsonProperty("country_currency_desc")
            String countryCurrencyDesc
    ) {}
}