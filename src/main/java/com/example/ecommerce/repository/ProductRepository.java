package com.example.ecommerce.repository;


import com.example.ecommerce.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductRepository extends BaseRepository<Product, Long> {
    Page<Product> findAllByDeletedFalse(Pageable pageable);
}

