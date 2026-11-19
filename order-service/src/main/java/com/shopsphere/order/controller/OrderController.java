package com.shopsphere.order.controller;

import com.shopsphere.order.entity.Order;
import com.shopsphere.order.dto.OrderRequest;
import com.shopsphere.order.client.ProductClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final ProductClient productClient;
    private final int maxItems;
    private final Map<Long, Order> orders = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    public OrderController(ProductClient productClient,
                           @Value("${shop.max-items-per-order:10}") int maxItems) {
        this.productClient = productClient;
        this.maxItems = maxItems;
    }

    @GetMapping
    public List<Order> findAll() {
        return List.copyOf(orders.values());
    }

    @PostMapping
    public ResponseEntity<?> place(@RequestBody OrderRequest request) {
        if (request.quantity() < 1 || request.quantity() > maxItems) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "quantity must be between 1 and " + maxItems));
        }
        return productClient.findProduct(request.productId())
                .<ResponseEntity<?>>map(product -> {
                    if (product.stock() < request.quantity()) {
                        return ResponseEntity.status(HttpStatus.CONFLICT)
                                .body(Map.of("error", "insufficient stock"));
                    }
                    BigDecimal total = product.price().multiply(BigDecimal.valueOf(request.quantity()));
                    Order order = new Order(sequence.incrementAndGet(), product.id(),
                            product.name(), request.quantity(), total);
                    orders.put(order.id(), order);
                    return ResponseEntity.status(HttpStatus.CREATED).body(order);
                })
                .orElseGet(() -> ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                        .body(Map.of("error", "product-service unavailable or product not found")));
    }
}
