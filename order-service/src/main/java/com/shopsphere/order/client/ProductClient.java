package com.shopsphere.order.client;

import com.shopsphere.order.dto.ProductDto;
import org.springframework.beans.factory.annotation.Value;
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

    private final String username;
    private final String password;

    public ProductClient(LoadBalancerClient loadBalancer,
                         CircuitBreakerFactory<?, ?> circuitBreakerFactory,
                         @Value("${product-service.username") String username,
                         @Value("${product-service.password") String password) {
        this.loadBalancer = loadBalancer;
        this.circuitBreakerFactory = circuitBreakerFactory;
        this.username = username;
        this.password = password;

    }

    /** Returns empty when product-service is down, slow or the product is missing (fallback). */
    public Optional<ProductDto> findProduct(Long id) {
        return circuitBreakerFactory.create("productService").run(
                () -> {
                    // Client-side load balancing: pick one registered instance from Eureka.
                    ServiceInstance instance = loadBalancer.choose(SERVICE_ID);
                    System.out.println("Product Service URI::::: "+instance.getUri());
                    System.out.println("Product Service ID:::::::"+instance.getServiceId());
                    if (instance == null) {
                        throw new IllegalStateException("No instance of " + SERVICE_ID + " available");
                    }
//                    return Optional.ofNullable(RestClient.create(instance.getUri().toString())
//                            .get()
//                            .uri("/api/products/{id}", id)
//                            .retrieve()
//                            .body(ProductDto.class));
//                },
//                throwable -> Optional.empty());
                    RestClient client = RestClient.builder()
                            .baseUrl(instance.getUri().toString())
                            .defaultHeaders(header->header.setBasicAuth("alice", "pass123"))
                            .build();
                    ProductDto product = client.get()
                            .uri("/api/products/{id}", id)
                            .retrieve()
                            .body(ProductDto.class);

                    return Optional.ofNullable(
                            product
                    );
    },
                throwable -> {
                    System.out.println("Product service call failed "+
                            throwable.getMessage());
                    throwable.printStackTrace();
                    return Optional.empty();
                }
        );
}
}