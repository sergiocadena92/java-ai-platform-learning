package com.aiplatform.core.service;

import com.aiplatform.core.domain.CountryCode;
import com.aiplatform.core.domain.MarketStatus;
import com.aiplatform.core.domain.Product;
import com.aiplatform.core.domain.ValidationResult;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ProductValidationServiceTest {

    private final ProductValidationService service =
            new ProductValidationService();

    @Test
    void shouldReturnReadyWhenAllConditionsAreMet() {

        var product = new Product(
                "PIXEL-10",
                new BigDecimal("799.99"),
                12,
                Set.of(CountryCode.US, CountryCode.CA)
        );

        var market = new MarketStatus(
                CountryCode.CA,
                true
        );

        var result = service.validate(product, market);

        var ready = assertInstanceOf(
                ValidationResult.Ready.class,
                result
        );

        assertEquals("PIXEL-10", ready.sku());
        assertEquals(CountryCode.CA, ready.country());
    }

    @Test
    void shouldReturnNotReadyWhenProductIsOutOfStock() {

        var product = new Product(
                "PIXEL-11",
                new BigDecimal("899.99"),
                0,
                Set.of(CountryCode.CA)
        );

        var market = new MarketStatus(
                CountryCode.CA,
                true
        );

        var result = service.validate(product, market);

        var notReady = assertInstanceOf(
                ValidationResult.NotReady.class,
                result
        );

        assertTrue(
                notReady.reasons()
                        .contains("Product is out of stock")
        );
    }

    @Test
    void shouldReturnAllReasonsWhenMultipleConditionsFail() {

        var product = new Product(
                "PIXEL-11",
                BigDecimal.ZERO,
                0,
                Set.of(CountryCode.US)
        );

        var market = new MarketStatus(
                CountryCode.CA,
                false
        );

        var result = service.validate(product, market);

        var notReady = assertInstanceOf(
                ValidationResult.NotReady.class,
                result
        );

        assertEquals(4, notReady.reasons().size());
    }
}