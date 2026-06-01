package com.sample.cartify.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.sample.cartify.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Product findByPrice(Double price);
}
