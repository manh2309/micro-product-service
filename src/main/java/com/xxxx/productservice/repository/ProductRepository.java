package com.xxxx.productservice.repository;

import com.xxxx.productservice.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, String> {
    List<Product> findByIdInAndIsDeletedFalse(List<String> ids);
}
