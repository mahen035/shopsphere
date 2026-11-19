package com.shopsphere.product.data;

import com.shopsphere.product.entity.Product;
import com.shopsphere.product.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedProducts(ProductRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new Product("Wireless Mouse", new BigDecimal("799.00"), 50));
                repository.save(new Product("Mechanical Keyboard", new BigDecimal("3499.00"), 20));
                repository.save(new Product("USB-C Hub", new BigDecimal("1499.00"), 35));
            }
        };
    }
}
