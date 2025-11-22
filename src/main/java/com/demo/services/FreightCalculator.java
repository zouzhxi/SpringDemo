package com.demo.services;

import com.demo.model.CargoEntity;
import com.demo.model.DestinationEntity;
import com.demo.model.FreightResultEntity;
import com.demo.model.PriceRuleEntity;
import com.demo.uitl.ChargeableWeightCalculator;
import com.demo.uitl.VolumeWeightCalculator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FreightCalculator {

    /**
     * 计算运费
     */
    public FreightResultEntity calculate(CargoEntity cargo, DestinationEntity destination,
                                         PriceRuleEntity priceRule) {
        FreightResultEntity result = new FreightResultEntity();
        result.setCargo(cargo);
        result.setDestination(destination);
        result.setPriceRule(priceRule);

        // 1. 计算体积重
        double volumeWeight = VolumeWeightCalculator.calculate(
                cargo.getLength(),
                cargo.getWidth(),
                cargo.getHeight(),
                priceRule.getVolumeDivisor()
        );
        cargo.setVolumeWeight(volumeWeight);
        result.setVolumeWeight(volumeWeight);

        // 2. 确定计费重量
        double actualWeight = cargo.getActualWeight();
        double chargeableWeight = Math.max(actualWeight, volumeWeight);
        // 应用新的计费重量计算规则
        double calculatedChargeableWeight = ChargeableWeightCalculator.calculateChargeableWeight(chargeableWeight);
        cargo.setChargeableWeight(calculatedChargeableWeight);
        result.setActualWeight(actualWeight);
        result.setChargeableWeight(calculatedChargeableWeight);

        // 3. 计算基础运费
        double basicFreight = calculateBasicFreight(calculatedChargeableWeight, priceRule);
        result.setBasicFreight(basicFreight);

        // 4. 计算首重和续重费用
        double firstWeight = priceRule.getFirstWeightKg();
        double firstWeightCost = priceRule.getFirstWeightPrice();

        double additionalWeight = Math.max(0, calculatedChargeableWeight - firstWeight);
        double additionalWeightCost = additionalWeight *
                priceRule.getAdditionalWeightPrice();

        result.setFirstWeightCost(firstWeightCost);
        result.setAdditionalWeightCost(additionalWeightCost);

        // 5. 增值服务费用（可选）
        double insuranceFee = calculateInsurance(cargo);
        double packagingFee = calculatePackaging(cargo);
        double customsFee = calculateCustoms(cargo, destination);

        result.setInsuranceFee(insuranceFee);
        result.setPackagingFee(packagingFee);
        result.setCustomsFee(customsFee);

        // 6. 计算总费用
        double totalCost = basicFreight + insuranceFee +
                packagingFee + customsFee;

        // 使用新方法计算包含附加费的总费用
        totalCost = ChargeableWeightCalculator.calculateFinalCost(
                totalCost, 
                ChargeableWeightCalculator.isRemoteArea(destination.getCode()), 
                ChargeableWeightCalculator.isPeakSeason(LocalDate.now()));

        // 检查最低收费
        if (totalCost < priceRule.getMinimumCharge()) {
            totalCost = priceRule.getMinimumCharge();
        }

        result.setTotalCost(totalCost);

        // 7. 生成计算详情
        result.setCalculationDetails(result.generateDetails());

        return result;
    }

    /**
     * 计算基础运费
     */
    private double calculateBasicFreight(double chargeableWeight,
                                         PriceRuleEntity priceRule) {
        double firstWeight = priceRule.getFirstWeightKg();
        double firstWeightPrice = priceRule.getFirstWeightPrice();
        double additionalPrice = priceRule.getAdditionalWeightPrice();

        if (chargeableWeight <= firstWeight) {
            return firstWeightPrice;
        } else {
            double additionalWeight = chargeableWeight - firstWeight;
            return firstWeightPrice + (additionalWeight * additionalPrice);
        }
    }

    /**
     * 计算保险费（可选，按货值的1%）
     */
    private double calculateInsurance(CargoEntity cargo) {
        // 简化实现，实际应从Cargo获取货值
        return 0.0; // 可扩展
    }

    /**
     * 计算包装费（可选）
     */
    private double calculatePackaging(CargoEntity cargo) {
        // 根据体积或重量计算
        double volume = cargo.getLength() * cargo.getWidth() *
                cargo.getHeight() / 1000000; // 转换为m³

        if (volume < 0.01) return 5.0;
        if (volume < 0.05) return 10.0;
        return 20.0;
    }

    /**
     * 计算关税（预估）
     */
    private double calculateCustoms(CargoEntity cargo, DestinationEntity destination) {
        if (!destination.isCustomsRequired()) {
            return 0.0;
        }

        // 简化实现，实际关税计算非常复杂
        // 这里假设按重量估算
        return cargo.getChargeableWeight() * 2.0;
    }

    /**
     * 批量计算运费
     */
    public List<FreightResultEntity> calculateBatch(List<CargoEntity> cargos,
                                                    DestinationEntity destination,
                                                    PriceRuleEntity priceRule) {
        List<FreightResultEntity> results = new ArrayList<>();

        for (CargoEntity cargo : cargos) {
            FreightResultEntity result = calculate(cargo, destination, priceRule);
            results.add(result);
        }

        return results;
    }

    /**
     * 对比不同运输方式
     */
    public List<FreightResultEntity> compareShippingMethods(
            CargoEntity cargo,
            DestinationEntity destination,
            List<PriceRuleEntity> priceRules) {

        List<FreightResultEntity> results = new ArrayList<>();

        for (PriceRuleEntity rule : priceRules) {
            if (rule.getDestinationCode().equals(destination.getCode())) {
                FreightResultEntity result = calculate(cargo, destination, rule);
                results.add(result);
            }
        }

        // 按价格排序
        results.sort((r1, r2) -> Double.compare(r1.getTotalCost(),
                r2.getTotalCost()));

        return results;
    }
}
