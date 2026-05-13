package com.example.dynamicpricingengine.strategy;

public class RegularPricingStrategy implements PricingStrategy {

    @Override
    public Double calculatePrice(Double basePrice) {

        return basePrice;
    }
}