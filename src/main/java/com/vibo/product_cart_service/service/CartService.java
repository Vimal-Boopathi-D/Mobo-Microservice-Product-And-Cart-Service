package com.vibo.product_cart_service.service;

import com.vibo.product_cart_service.dto.AddToCartRequest;
import com.vibo.product_cart_service.dto.CartDto;
import com.vibo.product_cart_service.dto.CartResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CartService {

    void addToCart(AddToCartRequest request,String userId);
    List<CartResponse> getUserCart(String userId);
    void editCart(String userId,CartDto dto);
    void deleteById(Long id, String userId);
}
