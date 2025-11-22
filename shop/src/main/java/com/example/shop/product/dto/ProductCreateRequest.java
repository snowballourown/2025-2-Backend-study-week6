package com.example.shop.product.dto;

import com.example.shop.member.common.message.ErrorMessage;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;


@Getter
public class ProductCreateRequest {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = ErrorMessage.NAME_NOT_NULL)
    @Size(min = 2  ,  max = 20)
    private String name;

    @NotNull(message = ErrorMessage.PRICE_NOT_NULL)
    private Integer price;

    @NotNull(message = ErrorMessage.QUANTITY_NOT_NULL)
    private Integer quantity;


    public ProductCreateRequest(Long id, Integer price, String name, Integer quantity) {
        this.id = id;
        this.price = price;
        this.name = name;
        this.quantity = quantity;
    }


}
