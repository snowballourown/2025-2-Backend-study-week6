package com.example.shop.product.repository;

import com.example.shop.product.Product;

import java.util.List;

public interface ProductRepository {
    public Product findById(Long Id);
    public List<Product> findAll();
    public void save(Product product);
    public Product findByName(String name);
    public void deleteById(Long id);
}
