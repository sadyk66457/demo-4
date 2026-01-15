package com.example.demo.service;

import com.example.demo.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();
    private Long nextId = 1L;

    public Product create(Product product) {
        product.setId(nextId++);
        products.add(product);
        return product;
    }

    public List<Product> getAll() {
        return products;
    }

    public Product update(Long id, Product updatedProduct) {
        for (Product product : products) {
            if (product.getId().equals(id)) {
                product.setName(updatedProduct.getName());
                product.setPrice(updatedProduct.getPrice());
                return product;
            }
        }
        return null;
    }

    public void delete(Long id) {
        products.removeIf(p -> p.getId().equals(id));
    }
}
