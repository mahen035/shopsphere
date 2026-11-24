package com.shopsphere.gateway.model;

import java.math.BigDecimal;

public record ReactiveProduct(
        Long id,
        String name,
        BigDecimal price,
        int stock
) {
}
