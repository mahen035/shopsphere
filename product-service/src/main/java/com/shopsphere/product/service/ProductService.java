package com.shopsphere.product.service;

import com.shopsphere.product.entity.Product;
import com.shopsphere.product.repository.ProductRepository;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository){
        this.repository = repository;
    }

    @PreAuthorize("hasAnyRole('CUSTOMER','ADMIN')")
    public List<Product> findAll(){
        return repository.findAll();
    }

    @PreAuthorize("isAuthenticated()")
    @PostAuthorize("returnObject.get().stock > 0")
    public Optional<Product> findById(Long id){
        return repository.findById(id);
    }
}

//@Secured("ROLE_ADMIN")

//@RolesAllowed("ADMIN")
