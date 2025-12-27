package com.vibo.product_cart_service.controller;

import com.vibo.product_cart_service.dto.AddToCartRequest;
import com.vibo.product_cart_service.dto.ApiResponse;
import com.vibo.product_cart_service.dto.CartDto;
import com.vibo.product_cart_service.dto.CartResponse;
import com.vibo.product_cart_service.facade.ProductAndCartFacade;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final ProductAndCartFacade productAndCartFacade;

    public CartController(ProductAndCartFacade productAndCartFacade) {
        this.productAndCartFacade = productAndCartFacade;
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<String>> addToCart(
            @RequestBody AddToCartRequest request,
            @RequestHeader("X-User-Id") String userId) {
        ApiResponse<String> response =productAndCartFacade.addToCart(request, userId);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CartResponse>>> getCart(
            @RequestHeader("X-User-Id") String userId) {
        ApiResponse<List<CartResponse>> response =productAndCartFacade.getUserCart(userId);
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }

    @PatchMapping("/update")
    public ResponseEntity<ApiResponse<Void>> editCartbyId(@RequestHeader("X-User-Id") String userId,@RequestBody CartDto dto){
         productAndCartFacade.editQuantity(userId,dto);
         return ResponseEntity.status(HttpStatus.OK).body(null);
    }

    @DeleteMapping("/remove/{id}")
    public ResponseEntity<Void> deleteById(
            @RequestHeader("X-User-Id") String userId,
            @PathVariable Long id) {

        System.out.println(userId+""+id);
        productAndCartFacade.deleteById(id, userId);
        return ResponseEntity.noContent().build();
    }

}

