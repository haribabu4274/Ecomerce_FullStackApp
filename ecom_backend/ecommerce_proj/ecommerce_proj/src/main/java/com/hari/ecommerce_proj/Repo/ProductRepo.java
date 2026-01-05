package com.hari.ecommerce_proj.Repo;

import com.hari.ecommerce_proj.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer> {
    @Query("SELECT P FROM Product P WHERE LOWER(P.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(P.description) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(P.brand) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(P.category) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Product> searchProducts(@Param("keyword") String keyword);

}
