package com.vibo.product_cart_service.dto;

import com.vibo.product_cart_service.entity.Product;

public class CartDto {
    private Long productId;
    private int quantity;

    public CartDto(Long productId,int quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
