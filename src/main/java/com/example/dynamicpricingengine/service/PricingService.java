package com.example.dynamicpricingengine.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.dynamicpricingengine.entity.PricingRule;
import com.example.dynamicpricingengine.repository.PricingRuleRepository;

@Service
public class PricingService {

    @Autowired
    private PricingRuleRepository pricingRuleRepository;

    public PricingRule addRule(PricingRule pricingRule) {
        return pricingRuleRepository.save(pricingRule);
    }

    public List<PricingRule> getAllRules() {
        return pricingRuleRepository.findAll();
    }
}