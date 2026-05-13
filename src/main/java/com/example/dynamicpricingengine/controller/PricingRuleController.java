package com.example.dynamicpricingengine.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.dynamicpricingengine.entity.PricingRule;
import com.example.dynamicpricingengine.service.PricingService;

@RestController
@RequestMapping("/rules")
public class PricingRuleController {

    @Autowired
    private PricingService pricingService;

    @PostMapping
    public PricingRule addRule(@RequestBody PricingRule pricingRule) {
        return pricingService.addRule(pricingRule);
    }

    @GetMapping
    public List<PricingRule> getAllRules() {
        return pricingService.getAllRules();
    }
}