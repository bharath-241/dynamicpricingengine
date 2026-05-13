package com.example.dynamicpricingengine.strategy;

public class WeekendPricingStrategy implements PricingStrategy {

    @Override
    public Double calculatePrice(Double basePrice) {

        return basePrice + (basePrice * 0.20);
    }
}