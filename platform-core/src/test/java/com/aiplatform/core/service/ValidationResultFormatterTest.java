package com.aiplatform.core.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.aiplatform.core.domain.CountryCode;
import com.aiplatform.core.domain.ValidationResult;

class ValidationResultFormatterTest {

    @Test
    void shouldFormatReadyResult() {
        var ready = new ValidationResult.Ready("PIXEL-10", CountryCode.US);

        var result = ValidationResultFormatter.format(ready);

        assertEquals("PIXEL-10 is ready for sale in US.", result);
    }

    @Test
    void shouldFormatNotReadyResult() {
        var notReady = new ValidationResult.NotReady("PIXEL-10", CountryCode.CA,
                List.of("Product is out of stock", "Market is disabled"));

        var result = ValidationResultFormatter.format(notReady);

        assertEquals("PIXEL-10 cannot be sold in CA. Reasons: Product is out of stock, Market is disabled", result);
    }

    @Test
    void shouldFormatFailedResult() {
        var failed = new ValidationResult.Failed("PIXEL-10", CountryCode.GB, "MARKET_SERVICE_UNAVAILABLE",
                "Invalid product data");

        var result = ValidationResultFormatter.format(failed);

        assertEquals("Validation failed for PIXEL-10 in GB [MARKET_SERVICE_UNAVAILABLE]: Invalid product data", result);
    }
}
