package com.example.shop.product.service;

import com.example.shop.product.Product;
import com.example.shop.product.dto.ProductCreateRequest;
import com.example.shop.product.dto.ProductUpdateRequest;

import java.util.List;

public interface ProductService {
    public Long createProduct(ProductCreateRequest request);
    public List<Product> getAllProducts();
    public Product getProductById(Long Id);
    public void updateProduct(Long Id, ProductUpdateRequest request);
    public void deleteProduct(Long id);
}
