package com.aiplatform.core.service;

import java.util.ArrayList;
import java.util.Objects;

import com.aiplatform.core.domain.MarketStatus;
import com.aiplatform.core.domain.Product;
import com.aiplatform.core.domain.ValidationResult;

public class ProductValidationService {
    public ValidationResult validate(Product product, MarketStatus market) {
        Objects.requireNonNull(product, "Product is required");
        Objects.requireNonNull(market, "Market status is required");

        var reasons = new ArrayList<String>();

        if (!market.enabled()) {
            reasons.add("Market is disabled");
        }

        if (product.price().signum() <= 0) {
            reasons.add("Product price must be positive");
        }

        if (product.stock() <= 0) {
            reasons.add("Product is out of stock");
        }

        if (!product.countries().contains(market.country())) {
            reasons.add("Product is not available in this country");
        }

        if (reasons.isEmpty()) {
            return new ValidationResult.Ready(product.sku(), market.country());
        }

        return new ValidationResult.NotReady(product.sku(), market.country(), reasons);
    }
}
