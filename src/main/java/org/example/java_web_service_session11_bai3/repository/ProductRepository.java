package org.example.java_web_service_session11_bai3.repository;


import org.example.java_web_service_session11_bai3.entity.Product;

public interface ProductRepository {
    Product findById(Long id);
    void save(Product product); // Giả định cập nhật stock
}
