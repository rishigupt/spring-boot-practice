package com.rishi.spring_boot_demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rishi.spring_boot_demo.domain.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
