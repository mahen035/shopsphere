package com.shopsphere.gateway.service;

import com.shopsphere.gateway.model.ReactiveProduct;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

@Service
public class ReactiveProductService {

    public Flux<ReactiveProduct> findAll(){
        return Flux.just(
                new ReactiveProduct(1L, "Mouse", new BigDecimal("699.00"), 20),
                new ReactiveProduct(2L, "KeyBoard", new BigDecimal("1699.00"), 10),
                new ReactiveProduct(3L, "Monitor", new BigDecimal("3699.00"), 5)
        );
    }

    public Mono<ReactiveProduct> findById(Long id){
      return findAll()
              .filter(product->product.id().equals(id))
              .next();
    }

    public Flux<ReactiveProduct> findByMaxPrice(BigDecimal maxPrice){
        return  findAll()
                .filter(product-> product.price().compareTo(maxPrice) <=0);
    }

}
