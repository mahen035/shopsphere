package com.shopsphere.product.controller;

import com.shopsphere.product.entity.Product;
import com.shopsphere.product.repository.ProductRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
@Tag(name="Products", description = "Product catalogue operations")
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductRepository repository;
    private final String currency;

    public ProductController(ProductRepository repository,
                             @Value("${shop.currency:INR}") String currency) {
        this.repository = repository;
        this.currency = currency;
    }

    @Operation(summary = "List all products",
    description = "Returns all products stored in the catalogue")
    @ApiResponse(responseCode = "200", description = "products returned successfully")
    @GetMapping
    public ResponseEntity<List<Product>> findAll() {

        return ResponseEntity.status(HttpStatus.OK).body(repository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> findById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Product create(@RequestBody Product product) {

        return repository.save(product);
    }

    /** Shows a value delivered by the Config Server. */
    @GetMapping("/config")
    public Map<String, String> config() {
        return Map.of("currency", currency);
    }
}
