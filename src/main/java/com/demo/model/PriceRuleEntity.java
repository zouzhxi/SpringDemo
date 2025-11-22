package com.demo.model;

public class PriceRuleEntity {
    private String id;
    private String destinationCode;     // 目的地代码
    private String shippingMethod;      // 运输方式（AIR, SEA, EXPRESS）
    private double firstWeightKg;       // 首重(kg)
    private double firstWeightPrice;    // 首重价格
    private double additionalWeightPrice; // 续重价格(每kg)
    private int volumeDivisor;          // 体积重除数
    private double minimumCharge;       //最低收费
    private String currency;            // 货币单位

    // Getter and Setter methods
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDestinationCode() {
        return destinationCode;
    }

    public void setDestinationCode(String destinationCode) {
        this.destinationCode = destinationCode;
    }

    public String getShippingMethod() {
        return shippingMethod;
    }

    public void setShippingMethod(String shippingMethod) {
        this.shippingMethod = shippingMethod;
    }

    public double getFirstWeightKg() {
        return firstWeightKg;
    }

    public void setFirstWeightKg(double firstWeightKg) {
        this.firstWeightKg = firstWeightKg;
    }

    public double getFirstWeightPrice() {
        return firstWeightPrice;
    }

    public void setFirstWeightPrice(double firstWeightPrice) {
        this.firstWeightPrice = firstWeightPrice;
    }

    public double getAdditionalWeightPrice() {
        return additionalWeightPrice;
    }

    public void setAdditionalWeightPrice(double additionalWeightPrice) {
        this.additionalWeightPrice = additionalWeightPrice;
    }

    public int getVolumeDivisor() {
        return volumeDivisor;
    }

    public void setVolumeDivisor(int volumeDivisor) {
        this.volumeDivisor = volumeDivisor;
    }

    public double getMinimumCharge() {
        return minimumCharge;
    }

    public void setMinimumCharge(double minimumCharge) {
        this.minimumCharge = minimumCharge;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }
}