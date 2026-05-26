package org.example.java_web_service_session11_bai3.repository;

import org.example.java_web_service_session11_bai3.entity.ShoppingCart;

import java.util.Optional;

public interface CartRepository {
    Optional<ShoppingCart> findByUserId(Long userId);
    ShoppingCart save(ShoppingCart cart);
}
