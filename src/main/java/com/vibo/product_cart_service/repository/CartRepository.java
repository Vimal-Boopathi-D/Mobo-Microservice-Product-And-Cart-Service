package com.vibo.product_cart_service.repository;

import com.vibo.product_cart_service.entity.CartItem;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

import java.util.List;
import java.util.Optional;

public interface CartRepository extends JpaRepository<CartItem,Long> {
    List<CartItem> findByUserId(String userId);
    Optional<CartItem> findByIdAndUserId(Long id, String userId);

    @Modifying
    @Transactional
    int deleteByIdAndUserId(Long id, String userId);
}
