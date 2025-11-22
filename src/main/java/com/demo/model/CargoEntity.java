package com.demo.model;

public class CargoEntity {
    private String id;
    private String name;                // 货物名称
    private double length;              // 长度(cm)
    private double width;               // 宽度(cm)
    private double height;              // 高度(cm)
    private double actualWeight;        // 实际重量(kg)
    private double volumeWeight;        // 体积重量(kg)
    private double chargeableWeight;    // 计费重量(kg)
    private String category;            // 类别


    

    /**
     * 计算体积重量
     * @param divisor 除数（空运6000，海运5000）
     */
    public void calculateVolumeWeight(int divisor) {
        this.volumeWeight = (length * width * height) / divisor;
        this.volumeWeight = Math.ceil(volumeWeight * 100) / 100; // 保留2位小数，向上取整
    }

    /**
     * 确定计费重量（实重和体积重中的较大值）
     */
    public void determineChargeableWeight() {
        this.chargeableWeight = Math.max(actualWeight, volumeWeight);
    }

    /**
     * 判断是否为抛货
     */
    public boolean isLightCargo() {
        return volumeWeight > actualWeight;
    }

    // Getter and Setter methods
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getActualWeight() {
        return actualWeight;
    }

    public void setActualWeight(double actualWeight) {
        this.actualWeight = actualWeight;
    }

    public double getVolumeWeight() {
        return volumeWeight;
    }

    public void setVolumeWeight(double volumeWeight) {
        this.volumeWeight = volumeWeight;
    }

    public double getChargeableWeight() {
        return chargeableWeight;
    }

    public void setChargeableWeight(double chargeableWeight) {
        this.chargeableWeight = chargeableWeight;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
