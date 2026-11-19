package com.shopsphere.order.dto;

public record OrderRequest(Long productId, int quantity) {
}
