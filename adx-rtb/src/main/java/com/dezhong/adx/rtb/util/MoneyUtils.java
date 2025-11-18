package com.dezhong.adx.rtb.util;

import java.math.BigDecimal;

/**
 * @author by wenfang.shen on 2022/10/21
 * 小数点截取：https://www.jianshu.com/p/064883e90c68
 */
public class MoneyUtils {
    /**
     * 商户金额单位对应支付定单金额单位（元对应分）比 1 ：100
     */
    public static final int SYS_MONEY_UNIT = 100;

    /**
     * 系统金额单位转到元（精确到分）
     *
     * @param amount - 金额（分）
     * @return - 金额（元）
     */
    public static BigDecimal sysUnitToYuan(Long amount) {
        if (amount == null) {
            return BigDecimal.ZERO;
        }

        BigDecimal result = new BigDecimal(amount).divide(new BigDecimal(SYS_MONEY_UNIT));
        result = result.setScale(2,BigDecimal.ROUND_DOWN);
        return result;
    }

    /**
     * 系统金额单位转到元（精确到分）
     *
     * @param amount - 金额（分）
     * @return - 金额（元）
     */
    public static BigDecimal sysUnitToYuan(Integer amount) {
        if (amount == null) {
            return BigDecimal.ZERO;
        }

        BigDecimal result = new BigDecimal(amount).divide(new BigDecimal(SYS_MONEY_UNIT));
        result = result.setScale(2,BigDecimal.ROUND_DOWN);
        return result;
    }

    /**
     * 系统金额单位转到元（精确到分）
     *
     * @param amount - 金额（分）
     * @return - 金额（元）
     */
    public static BigDecimal sysUnitToYuanP(BigDecimal amount) {
        if (amount == null) {
            return BigDecimal.ZERO.setScale(2);
        }

        BigDecimal result = amount.divide(new BigDecimal(SYS_MONEY_UNIT));
        result = result.setScale(2,BigDecimal.ROUND_DOWN);
        return result;
    }

    /**
     * 系统金额单位转到元（精确到分）
     *
     * @param amount - 金额（分）
     * @return - 金额（元）
     */
    public static Integer yuanTosysUnit(BigDecimal amount) {
        if (amount == null) {
            return 0;
        }

        BigDecimal result = amount.multiply(new BigDecimal(SYS_MONEY_UNIT));
        result = result.setScale(0,BigDecimal.ROUND_DOWN);
        return result.intValue();
    }


    public static void main(String args[]) {
        System.out.println(sysUnitToYuanP(BigDecimal.valueOf(1)));
    }
}
