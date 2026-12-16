package com.xxxx.productservice.repository;

import com.xxxx.productservice.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, String> {
    List<Product> findByIdInAndIsDeletedFalse(List<String> ids);

    @Modifying
    @Query("UPDATE Product p SET p.stock = p.stock - :qty WHERE p.id =:id AND p.stock >= :qty AND p.isDeleted = false ")
    int deductStock(@Param("id") String id, @Param("qty") int qty);
}
