# ShopSphere – e-commerce microservices starter

Java 17+ · Spring Boot 4.1.x · Spring Cloud 2025.1.x

| Module           | Port | Pattern                                   |
|------------------|------|-------------------------------------------|
| discovery-server | 8761 | Service discovery (Eureka)                |
| config-server    | 8888 | Centralised config (native, `/config/*`)  |
| api-gateway      | 8080 | API gateway, routes via `lb://`           |
| product-service  | 8081 | Catalogue, JPA + H2                       |
| order-service    | 8082 | Orders, load-balanced client + circuit breaker |

## Build
    mvn clean verify

## Run (in this order, one terminal each)
    mvn -pl discovery-server spring-boot:run
    mvn -pl config-server spring-boot:run
    mvn -pl product-service spring-boot:run
    mvn -pl order-service spring-boot:run
    mvn -pl api-gateway spring-boot:run

## Try it
    curl http://localhost:8080/api/products
    curl -X POST http://localhost:8080/api/orders \
         -H "Content-Type: application/json" -d '{"productId":1,"quantity":2}'

Stop product-service and repeat the POST to see the circuit-breaker fallback (HTTP 503).
