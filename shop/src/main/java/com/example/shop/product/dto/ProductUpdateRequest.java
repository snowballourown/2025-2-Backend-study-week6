package com.example.shop.product.dto;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
public class ProductUpdateRequest {


    private Integer price;
    private Integer quantity;

    public ProductUpdateRequest(Integer price, Integer quantity) {
        this.price = price;
        this.quantity = quantity;
    }
}
