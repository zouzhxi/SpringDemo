package com.demo.uitl;

public class VolumeWeightCalculator {

    // 标准除数
    public static final int AIR_DIVISOR = 6000;    // 空运
    public static final int SEA_DIVISOR = 5000;    // 海运
    public static final int EXPRESS_DIVISOR = 5000; // 快递

    /**
     * 计算体积重量
     * @param length 长度(cm)
     * @param width 宽度(cm)
     * @param height 高度(cm)
     * @param divisor 除数
     * @return 体积重量(kg)
     */
    public static double calculate(double length, double width,
                                   double height, int divisor) {
        double volume = length * width * height;
        double volumeWeight = volume / divisor;

        // 向上取整到0.5kg
        return Math.ceil(volumeWeight * 2) / 2.0;
    }

    /**
     * 根据运输方式计算体积重
     */
    public static double calculate(double length, double width,
                                   double height, String shippingMethod) {
        int divisor;
        switch (shippingMethod.toUpperCase()) {
            case "SEA":
                divisor = SEA_DIVISOR;
                break;
            case "EXPRESS":
                divisor = EXPRESS_DIVISOR;
                break;
            case "AIR":
            default:
                divisor = AIR_DIVISOR;
        }

        return calculate(length, width, height, divisor);
    }
}
