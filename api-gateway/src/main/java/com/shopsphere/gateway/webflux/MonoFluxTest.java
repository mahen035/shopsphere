package com.shopsphere.gateway.webflux;

/**
 * In our application customer requests information from the API Gateway
 * The information should contain application name, Programming model,
 * Message, Timestamp
 */

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class MonoFluxTest {

    public static void main(String[] args) {
        //Mono Example
//       Mono<?> monoString = Mono.just("ReactiveProgramming")
//               .then(Mono.error(new RuntimeException("Exception Occurred")))
//               .log();
//       monoString.subscribe(System.out::println, (e)->System.out.println(e.getMessage()));

        //Flux Example
       Flux<String> fluxString =  Flux.just("Spring","Spring Boot",
               "Hibernate", "Microservice").log();
       fluxString.subscribe(System.out::println);

    }

}
