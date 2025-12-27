package com.vibo.product_cart_service.controller;
import com.vibo.product_cart_service.clients.UserClient;
import com.vibo.product_cart_service.dto.ApiResponse;
import com.vibo.product_cart_service.dto.ProductDto;
import com.vibo.product_cart_service.entity.Product;
import com.vibo.product_cart_service.facade.ProductAndCartFacade;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private  final UserClient userClient;
    private  final ProductAndCartFacade productAndCartFacade;

    public ProductController(UserClient userClient, ProductAndCartFacade productAndCartFacade) {
        this.userClient = userClient;
        this.productAndCartFacade = productAndCartFacade;
    }

    @GetMapping("/exist")
    public ResponseEntity<ApiResponse<Boolean>> userExist(@RequestParam String userId) {

        ResponseEntity<ApiResponse<Boolean>> response = userClient.userExists(userId);
        return ResponseEntity.status(response.getStatusCode()).body(response.getBody());
    }


    @PostMapping("/add")
    public ResponseEntity<ApiResponse<Product>> create(@RequestBody ProductDto productDto) {
         productAndCartFacade.save(productDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }

    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<Product>>> all() {
        ApiResponse<List<Product>> response =productAndCartFacade.findAll();
        return ResponseEntity.status(response.getStatusCode()).body(response);
    }
}
