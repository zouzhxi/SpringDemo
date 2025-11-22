package com.demo.model;

public class DestinationEntity {
    private String code;                // 国家/地区代码（如US, UK, DE 或 CN-XJ）
    private String name;                // 国家/地区名称
    private String region;              // 区域（欧洲、北美等）
    private int deliveryDays;           // 配送时效（天）
    private boolean customsRequired;    // 是否需要清关

    // Getter and Setter methods
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getDeliveryDays() {
        return deliveryDays;
    }

    public void setDeliveryDays(int deliveryDays) {
        this.deliveryDays = deliveryDays;
    }

    public boolean isCustomsRequired() {
        return customsRequired;
    }

    public void setCustomsRequired(boolean customsRequired) {
        this.customsRequired = customsRequired;
    }
}