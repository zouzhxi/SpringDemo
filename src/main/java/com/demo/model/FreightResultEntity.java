package com.demo.model;

public class FreightResultEntity {
    private CargoEntity cargo;
    private DestinationEntity destination;
    private PriceRuleEntity priceRule;

    private double actualWeight;        // 实际重量
    private double volumeWeight;        // 体积重量
    private double chargeableWeight;    // 计费重量

    private double firstWeightCost;     // 首重费用
    private double additionalWeightCost; // 续重费用
    private double basicFreight;        // 基础运费

    private double insuranceFee;        // 保险费
    private double packagingFee;        // 包装费
    private double customsFee;          // 关税（预估）

    private double totalCost;           // 总费用

    private String calculationDetails;  // 计算详情

    /**
     * 生成计算详情说明
     */
    public String generateDetails() {
        StringBuilder details = new StringBuilder();
        details.append("=== 运费计算详情 ===\n");
        details.append(String.format("货物：%s\n", cargo.getName()));
        details.append(String.format("目的地：%s\n", destination.getName()));
        details.append(String.format("运输方式：%s\n", priceRule.getShippingMethod()));
        details.append("\n--- 重量信息 ---\n");
        details.append(String.format("尺寸：%.2f×%.2f×%.2f cm\n",
                cargo.getLength(), cargo.getWidth(), cargo.getHeight()));
        details.append(String.format("实际重量：%.2f kg\n", actualWeight));
        details.append(String.format("体积重量：%.2f kg\n", volumeWeight));
        details.append(String.format("计费重量：%.2f kg %s\n", chargeableWeight,
                cargo.isLightCargo() ? "(抛货)" : ""));
        details.append("\n--- 费用明细 ---\n");
        details.append(String.format("首重费用：%.2f 元\n", firstWeightCost));
        details.append(String.format("续重费用：%.2f 元\n", additionalWeightCost));
        details.append(String.format("基础运费：%.2f 元\n", basicFreight));

        if (insuranceFee > 0) {
            details.append(String.format("保险费：%.2f 元\n", insuranceFee));
        }
        if (packagingFee > 0) {
            details.append(String.format("包装费：%.2f 元\n", packagingFee));
        }
        if (customsFee > 0) {
            details.append(String.format("关税（预估）：%.2f 元\n", customsFee));
        }

        // 添加偏远地区附加费说明
        if (com.demo.uitl.ChargeableWeightCalculator.isRemoteArea(destination.getCode())) {
            details.append("\n偏远地区附加费：30%");
        }

        // 添加旺季附加费说明
        if (com.demo.uitl.ChargeableWeightCalculator.isPeakSeason(java.time.LocalDate.now())) {
            details.append("\n旺季附加费：20%");
        }

        details.append(String.format("\n总费用：%.2f 元\n", totalCost));
        details.append("==================\n");

        return details.toString();
    }

    // Getter and Setter methods
    public CargoEntity getCargo() {
        return cargo;
    }

    public void setCargo(CargoEntity cargo) {
        this.cargo = cargo;
    }

    public DestinationEntity getDestination() {
        return destination;
    }

    public void setDestination(DestinationEntity destination) {
        this.destination = destination;
    }

    public PriceRuleEntity getPriceRule() {
        return priceRule;
    }

    public void setPriceRule(PriceRuleEntity priceRule) {
        this.priceRule = priceRule;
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

    public double getFirstWeightCost() {
        return firstWeightCost;
    }

    public void setFirstWeightCost(double firstWeightCost) {
        this.firstWeightCost = firstWeightCost;
    }

    public double getAdditionalWeightCost() {
        return additionalWeightCost;
    }

    public void setAdditionalWeightCost(double additionalWeightCost) {
        this.additionalWeightCost = additionalWeightCost;
    }

    public double getBasicFreight() {
        return basicFreight;
    }

    public void setBasicFreight(double basicFreight) {
        this.basicFreight = basicFreight;
    }

    public double getInsuranceFee() {
        return insuranceFee;
    }

    public void setInsuranceFee(double insuranceFee) {
        this.insuranceFee = insuranceFee;
    }

    public double getPackagingFee() {
        return packagingFee;
    }

    public void setPackagingFee(double packagingFee) {
        this.packagingFee = packagingFee;
    }

    public double getCustomsFee() {
        return customsFee;
    }

    public void setCustomsFee(double customsFee) {
        this.customsFee = customsFee;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }

    public String getCalculationDetails() {
        return calculationDetails;
    }

    public void setCalculationDetails(String calculationDetails) {
        this.calculationDetails = calculationDetails;
    }
}
