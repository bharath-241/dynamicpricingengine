package com.example.dynamicpricingengine.dto;

public class PriceResponseDto {

    private Double basePrice;

    private Double finalPrice;

    private String pricingType;

    public PriceResponseDto() {

    }

    public PriceResponseDto(Double basePrice, Double finalPrice, String pricingType) {
        this.basePrice = basePrice;
        this.finalPrice = finalPrice;
        this.pricingType = pricingType;
    }

    public Double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(Double basePrice) {
        this.basePrice = basePrice;
    }

    public Double getFinalPrice() {
        return finalPrice;
    }

    public void setFinalPrice(Double finalPrice) {
        this.finalPrice = finalPrice;
    }

    public String getPricingType() {
        return pricingType;
    }

    public void setPricingType(String pricingType) {
        this.pricingType = pricingType;
    }
}