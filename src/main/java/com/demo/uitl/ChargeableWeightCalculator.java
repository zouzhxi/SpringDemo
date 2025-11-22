package com.demo.uitl;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 * 计费重量计算器
 * 处理各种复杂的计费重量计算规则
 */
public class ChargeableWeightCalculator {
    
    // 偏远地区代码集合示例
    private static final Set<String> REMOTE_AREAS = new HashSet<>();
    
    static {
        // 示例偏远地区代码
        REMOTE_AREAS.add("CN-XJ"); // 新疆
        REMOTE_AREAS.add("CN-XZ"); // 西藏
        REMOTE_AREAS.add("CN-QH"); // 青海
        REMOTE_AREAS.add("CN-GS"); // 甘肃
        REMOTE_AREAS.add("CN-NM"); // 内蒙古
        REMOTE_AREAS.add("CN-HL"); // 黑龙江
        REMOTE_AREAS.add("CN-YN"); // 云南
    }
    
    /**
     * 根据重量和规则计算最终计费重量
     * 
     * @param weight 原始重量
     * @return 计算后的计费重量
     */
    public static double calculateChargeableWeight(double weight) {
        if (weight < 1.0) {
            // 当计费重量<1kg时，按1kg计算
            return 1.0;
        } else if (weight >= 1.0 && weight <= 5.0) {
            // 当计费重量在1-5kg时，每0.5kg为一个计费单位（向上取整）
            return Math.ceil(weight * 2) / 2.0;
        } else {
            // 当计费重量>5kg时，每1kg为一个计费单位（向上取整）
            return Math.ceil(weight);
        }
    }
    
    /**
     * 检查是否是偏远地区
     * 
     * @param areaCode 地区代码
     * @return 是否是偏远地区
     */
    public static boolean isRemoteArea(String areaCode) {
        return REMOTE_AREAS.contains(areaCode);
    }
    
    /**
     * 检查是否是节假日（旺季）
     * 
     * @param date 检查的日期
     * @return 是否是旺季
     */
    public static boolean isPeakSeason(LocalDate date) {
        // 示例：春节期间（通常为农历正月初一前后各15天）
        // 这里简化为公历1月和2月为旺季
        return date.getMonthValue() == 1 || date.getMonthValue() == 2;
    }
    
    /**
     * 计算包含附加费的总费用
     * 
     * @param baseCost 基础费用
     * @param isRemoteArea 是否偏远地区
     * @param isPeakSeason 是否旺季
     * @return 最终费用
     */
    public static double calculateFinalCost(double baseCost, boolean isRemoteArea, boolean isPeakSeason) {
        double finalCost = baseCost;
        
        // 添加偏远地区附加费
        if (isRemoteArea) {
            finalCost *= 1.3; // 加收30%偏远地区附加费
        }

        // 添加旺季附加费
        if (isPeakSeason) {
            finalCost *= 1.2; // 加收20%旺季附加费
        }
        
        return finalCost;
    }
}