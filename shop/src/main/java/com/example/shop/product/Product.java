package com.example.shop.product;

import com.example.shop.order.OrderProduct;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@Getter
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Long id;

    @Column(name = "product_price")
    private Integer price;

    private String name;

    @OneToMany(mappedBy = "product")
    private List<OrderProduct> orderProducts = new ArrayList<>();

    private Integer quantity;


    public Product( Integer price, String name, Integer quantity) {
        this.price = price;
        this.name = name;
        this.quantity = quantity;
    }


    public void updateInfo(Integer price, Integer quantity) {
            this.price = price;
            this.quantity = quantity;
    }
}
