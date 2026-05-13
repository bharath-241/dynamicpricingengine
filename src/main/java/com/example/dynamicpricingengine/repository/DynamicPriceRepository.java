package com.example.dynamicpricingengine.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.dynamicpricingengine.entity.DynamicPrice;

public interface DynamicPriceRepository
        extends JpaRepository<DynamicPrice, Long> {

}