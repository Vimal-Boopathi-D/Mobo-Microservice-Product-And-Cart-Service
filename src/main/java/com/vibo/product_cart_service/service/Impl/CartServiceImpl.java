package com.vibo.product_cart_service.service.Impl;

import com.vibo.product_cart_service.clients.UserClient;
import com.vibo.product_cart_service.dto.AddToCartRequest;
import com.vibo.product_cart_service.dto.ApiResponse;
import com.vibo.product_cart_service.dto.CartDto;
import com.vibo.product_cart_service.dto.CartResponse;
import com.vibo.product_cart_service.entity.CartItem;
import com.vibo.product_cart_service.entity.Product;
import com.vibo.product_cart_service.repository.CartRepository;
import com.vibo.product_cart_service.service.CartService;
import com.vibo.product_cart_service.service.ProductService;
import jakarta.transaction.Transactional;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CartServiceImpl implements CartService {
    private final CartRepository cartRepository;
    private final ProductService productService;
    private final UserClient userClient;
    public CartServiceImpl(CartRepository cartRepository, ProductService productService, UserClient userClient) {
        this.cartRepository = cartRepository;
        this.productService = productService;
        this.userClient = userClient;
    }

    @Override
    public void addToCart(AddToCartRequest request,String userId) {
        ApiResponse<Boolean> response =
                userClient.userExists(userId).getBody();

        if (response == null || !Boolean.TRUE.equals(response.getData())) {
            throw new RuntimeException("User not found: " + userId);
        }

        productService.getById(request.getProductId());
        CartItem item = new CartItem();
        item.setUserId(userId);
        Product product = productService.getById(request.getProductId());
        item.setProduct(product);
        item.setQuantity(request.getQuantity());

        cartRepository.save(item);
    }

    @Override
    @Transactional
    public List<CartResponse> getUserCart(String userId) {

        return cartRepository.findByUserId(userId)
                .stream()
                .map(item -> {
                    Product product = item.getProduct();
                    return new CartResponse(item.getId(),product.getId(),product.getName(),item.getQuantity(),product.getPrice()*item.getQuantity(),product.getCategory(),product.getDiscount(),product.getRating(),product.getDescription(),product.getImg());
                })
                .toList();
    }

    @Override
    @Transactional
    public void editCart(String userId,CartDto dto) {
        CartItem cartItem= cartRepository.findByIdAndUserId(dto.getProductId(), userId).orElseThrow(() -> new RuntimeException("Item not found"));
        cartItem.setQuantity(dto.getQuantity());
        cartRepository.save(cartItem);
    }

    @Override
    @Transactional
    public void deleteById(Long id, String userId) {
        int deleted = cartRepository.deleteByIdAndUserId(id, userId);
        if (deleted == 0) {
            throw new RuntimeException("Delete failed: row not found or user mismatch");
        }    }
}
