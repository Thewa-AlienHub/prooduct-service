package com.sliit.prooductservice.repository;

import com.sliit.prooductservice.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Long> {
}
