package com.shopsphere.order.client;

import com.shopsphere.order.dto.ProductDto;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Optional;

@Component
public class ProductClient {

    private static final String SERVICE_ID = "product-service";

    private final LoadBalancerClient loadBalancer;
    private final CircuitBreakerFactory<?, ?> circuitBreakerFactory;

    public ProductClient(LoadBalancerClient loadBalancer,
                         CircuitBreakerFactory<?, ?> circuitBreakerFactory) {
        this.loadBalancer = loadBalancer;
        this.circuitBreakerFactory = circuitBreakerFactory;
    }

    /** Returns empty when product-service is down, slow or the product is missing (fallback). */
    public Optional<ProductDto> findProduct(Long id) {
        return circuitBreakerFactory.create("productService").run(
                () -> {
                    // Client-side load balancing: pick one registered instance from Eureka.
                    ServiceInstance instance = loadBalancer.choose(SERVICE_ID);
                    if (instance == null) {
                        throw new IllegalStateException("No instance of " + SERVICE_ID + " available");
                    }
                    return Optional.ofNullable(RestClient.create(instance.getUri().toString())
                            .get()
                            .uri("/api/products/{id}", id)
                            .retrieve()
                            .body(ProductDto.class));
                },
                throwable -> Optional.empty());
    }
}