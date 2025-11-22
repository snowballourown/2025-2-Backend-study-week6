package com.example.shop.product.service;


import com.example.shop.member.common.exception.BadRequestException;
import com.example.shop.member.common.message.ErrorMessage;
import com.example.shop.product.Product;
import com.example.shop.product.dto.ProductCreateRequest;
import com.example.shop.product.dto.ProductUpdateRequest;
import com.example.shop.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class ProductServiceImple implements  ProductService{

    private final ProductRepository productRepository;

    @Override
    public Long createProduct(ProductCreateRequest request) {
        Product existingProduct = productRepository.findByName(request.getName());
        if (existingProduct != null) {
            throw new BadRequestException(ErrorMessage.PRODUCT_ALREADY_EXIST + request.getId());
        }

        if (request.getPrice() < 0)
        {
            throw new BadRequestException(ErrorMessage.PRODUCT_NEGATIVE_NOT + request.getPrice()) ;
        }
        if (request.getQuantity() <= 0)
        {
            throw new BadRequestException(ErrorMessage.PRODUCT_NEGATIVE_NOT + request.getQuantity()) ;
        }

        Product product = new Product(
                request.getPrice(),
                request.getName(),
                request.getQuantity()
        );

        productRepository.save(product);

        return product.getId();

    }


    @Transactional(readOnly = true)
    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Product getProductById(Long Id) {
        Product product = productRepository.findById(Id);

        if (product == null) {
            throw new BadRequestException(ErrorMessage.PRODUCT_NOT_FOUND);
        }
        return product;
    }

    @Override
    public void updateProduct(Long Id, ProductUpdateRequest request) {
        Product product = productRepository.findById(Id);

        if (product == null) {
            throw new BadRequestException(ErrorMessage.PRODUCT_NOT_FOUND);
        }

        Integer Price = request.getPrice() != null ?
                request.getPrice() : product.getPrice();
        Integer Quantity = request.getQuantity() != null ?
                request.getQuantity() : product.getQuantity();

        //상품 정수 수정(domain 객체의  메소드 사용)
        product.updateInfo(request.getPrice(), request.getQuantity());
    }


    @Override
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id);

        if (product == null) {
            throw new BadRequestException(ErrorMessage.PRODUCT_NOT_FOUND);
            //repository를 통해 삭제
        }
        productRepository.deleteById(product.getId());
    }

}