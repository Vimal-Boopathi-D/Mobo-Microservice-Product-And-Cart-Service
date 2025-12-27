package com.vibo.product_cart_service.clients;

import com.vibo.product_cart_service.dto.ApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name="user-service",url = "http://localhost:8081")
public interface UserClient {


    @GetMapping("user/exists")
    ResponseEntity<ApiResponse<Boolean>> userExists(
            @RequestParam("userId") String userId
    );
}
