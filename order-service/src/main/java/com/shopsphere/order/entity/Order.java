package com.shopsphere.order.entity;

import java.math.BigDecimal;

public record Order(Long id, Long productId, String productName, int quantity, BigDecimal total) {
}
