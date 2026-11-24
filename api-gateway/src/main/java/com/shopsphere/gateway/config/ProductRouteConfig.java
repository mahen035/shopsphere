package com.shopsphere.gateway.config;

import com.shopsphere.gateway.handler.ProductHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.accept;
import static org.springframework.web.reactive.function.server.RequestPredicates.contentType;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class ProductRouteConfig {

    @Bean
    RouterFunction<ServerResponse> productRoutes(ProductHandler handler){

        return route()
                .path("/functional/products", builder->builder
                        .nest(accept(MediaType.APPLICATION_JSON),
                                nested -> nested
                                        .GET("", handler::findAll)
                                        .GET("/{id}",handler::findById) ))
                .build();
    }
}
