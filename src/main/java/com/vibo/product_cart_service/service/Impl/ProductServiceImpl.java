package com.vibo.product_cart_service.service.Impl;

import com.vibo.product_cart_service.dto.ProductDto;
import com.vibo.product_cart_service.dto.ProductResponse;
import com.vibo.product_cart_service.entity.Product;
import com.vibo.product_cart_service.mapper.ProductMapper;
import com.vibo.product_cart_service.repository.ProductRepository;
import com.vibo.product_cart_service.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductServiceImpl(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    @Override
    public void save(ProductDto productDto) {
        Product product = productMapper.toEntity(productDto);
         productRepository.save(product);
    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();    }

    @Override
    public Product getById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));    }

    @Override
    public List<ProductResponse> search(String keyword) {

        List<Product> products = productRepository.findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
                                keyword,
                                keyword
                        );

        List<ProductResponse> list = new ArrayList<>();
        for (Product product : products) {
            ProductResponse productResponse = mapToResponse(product);
            list.add(productResponse);
        }
        return list;
    }

    private ProductResponse mapToResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .price(product.getPrice())
                .build();
    }

    @Override
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }
}
