package com.projectai.aithaykhue.repository;

import com.projectai.aithaykhue.entity.Products;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Products, Integer> {
    List<Products> findByIsActiveTrue();


    @Query("""
    SELECT p FROM products p
    WHERE p.isActive = true
      AND (:keyword = '' OR LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')))
      AND (:category = '' OR LOWER(p.category.name) = LOWER(:category))
""")
    Page<Products> searchProducts(String keyword, String category, Pageable pageable);

}
