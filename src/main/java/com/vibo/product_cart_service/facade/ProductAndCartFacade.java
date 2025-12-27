package com.vibo.product_cart_service.facade;

import com.vibo.product_cart_service.dto.*;
import com.vibo.product_cart_service.entity.Product;
import com.vibo.product_cart_service.service.CartService;
import com.vibo.product_cart_service.service.ProductService;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductAndCartFacade {
    private final ProductService productService;
    private final CartService cartService;

    public ProductAndCartFacade(ProductService productService, CartService cartService) {
        this.productService = productService;
        this.cartService = cartService;
    }

    public void save(ProductDto productDto) {
         productService.save(productDto);
    }

    public ApiResponse<List<Product>> findAll() {
        List<Product> products= productService.findAll();
        return new ApiResponse<>(200,"Added to cart",products);
    }

    public ApiResponse<String> addToCart(AddToCartRequest request, String userId) {
         cartService.addToCart(request,userId);
        return new ApiResponse<>(201,"Added to cart",null);
    }

    public ApiResponse<List<CartResponse>> getUserCart(String userId) {
        List<CartResponse> userCarts= cartService.getUserCart(userId);
        return new ApiResponse<>(201,"Cart list fetched successfully",userCarts);

    }

    public void editQuantity(String userId,CartDto dto) {
         cartService.editCart(userId,dto);
    }

    public void deleteById(Long id, String userId) {
        cartService.deleteById(id,userId);
    }
}
