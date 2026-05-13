package com.example.dynamicpricingengine.strategy;

public class FestivalPricingStrategy implements PricingStrategy {

    @Override
    public Double calculatePrice(Double basePrice) {

        return basePrice + (basePrice * 0.50);
    }
}