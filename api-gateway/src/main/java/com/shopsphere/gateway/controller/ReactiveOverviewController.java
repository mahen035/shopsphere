package com.shopsphere.gateway.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api/info")
public class ReactiveOverviewController {

    @GetMapping("/app")
    public Mono<Map<String, Object>> info(){
        return Mono.just(Map.of(
                "Application Name", "ShopSphere API Gateway",
                "Programming Model", "Spring WebFlux",
                "message", "Hello from reactive endpoint",
                "timestamp", Instant.now().toString()
        ));
    }
}

/**
 * A customer wants to browse the product catalogue
 * filter products by price and retrieve one product.
 * The gateway must demonstrate reactive data sources and
 * common reactor operations before any database integration happens.
 *
 * Sol: A small in memory catalogue can be exposed from the gateway
 *      using Flux and Mono
 *
 */
