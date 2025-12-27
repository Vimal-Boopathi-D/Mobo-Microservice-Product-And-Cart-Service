package com.vibo.product_cart_service.service;

import com.vibo.product_cart_service.dto.ProductDto;
import com.vibo.product_cart_service.dto.ProductResponse;
import com.vibo.product_cart_service.entity.Product;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Component
public interface ProductService {
    void save(ProductDto product);
    List<Product> findAll();
    Product getById(Long id);
    List<ProductResponse> search(String keyword);
    List<Product> getProductsByCategory(String category);
}
