package com.shopsphere.order.health;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.health.contributor.Health;
import org.springframework.boot.health.contributor.HealthIndicator;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Component("productService")
public class ProductServiceHealthIndicator implements HealthIndicator {

    private final RestClient restClient;

    public ProductServiceHealthIndicator(RestClient.Builder builder
                                        ){

        this.restClient = builder.baseUrl("http://localhost:8081").build();
    }
    @Override
    public @Nullable Health health(boolean includeDetails) {


        return HealthIndicator.super.health(includeDetails);
    }

    @Override
    public @Nullable Health health() {

        ResponseEntity<Map> response = restClient.get().uri("/actuator/health")
                .retrieve().toEntity(Map.class);

        Object status = response.getBody() == null ?null:response.getBody().get("status");
        if(response.getStatusCode().is2xxSuccessful() && "UP".equals(status)){
            return Health.up()
                    .withDetail("Service", "Product Service")
                    .withDetail("url", "http://localhost:8081")
                    .build();
        }
        return
                Health.down()
                        .withDetail("Service", "Product Service")
                        .withDetail("reason", "Service is not healthy")
                        .build();

    }
}
