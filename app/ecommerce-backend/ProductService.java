package com.devsecops.ecommerce.service;

import com.devsecops.ecommerce.model.Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    public List<Product> getProducts() {

        return List.of(
                new Product(1L, "Laptop", 65000),
                new Product(2L, "Mouse", 700),
                new Product(3L, "Keyboard", 1800)
        );

    }

}
