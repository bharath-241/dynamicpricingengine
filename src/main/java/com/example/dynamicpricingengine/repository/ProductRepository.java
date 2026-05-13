package com.example.dynamicpricingengine.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.dynamicpricingengine.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}