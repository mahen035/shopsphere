package com.shopsphere.gateway.handler;

import com.shopsphere.gateway.model.ReactiveProduct;
import com.shopsphere.gateway.service.ReactiveProductService;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
public class ProductHandler {

    private final ReactiveProductService service;

    public ProductHandler(ReactiveProductService service){
        this.service = service;
    }

    public Mono<ServerResponse> findAll(ServerRequest request){
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(service.findAll(), ReactiveProduct.class);
    }

    public Mono<ServerResponse> findById(ServerRequest request){

        return service.findById(Long.valueOf(request.pathVariable("id")))
                .flatMap(product->ServerResponse.ok().bodyValue(product))
                .switchIfEmpty(ServerResponse.notFound().build());
    }


}
