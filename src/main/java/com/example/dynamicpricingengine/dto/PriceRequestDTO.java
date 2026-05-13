package com.example.dynamicpricingengine.dto;

public class PriceRequestDTO {

    private Double basePrice;

    private String type;

    public PriceRequestDTO() {

    }

    public PriceRequestDTO(Double basePrice, String type) {

        this.basePrice = basePrice;
        this.type = type;
    }

    public Double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(Double basePrice) {
        this.basePrice = basePrice;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}