package com.example.dynamicpricingengine.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.dynamicpricingengine.entity.PricingRule;

public interface PricingRuleRepository extends JpaRepository<PricingRule, Long> {

}