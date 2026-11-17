package com.companny.pinponalv.shoptech.repository;

import com.companny.pinponalv.shoptech.model.Products;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Products,Long> {
    Page<Products> findByCategoryId(Long id, Pageable pageable);
    boolean existsByCategoryId(Long id);
}
