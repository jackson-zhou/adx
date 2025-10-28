package com.dezhong.adx.rtb.manager.xingyunnew.enums;

import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2021/11/25 20:45
 */
@Getter
public enum XingYunNewCarrierTypeReqEnum {
    //定义 枚举  为
    UNKNOWN("", "其他"),
    //定义 枚举  为
    CARRIER_CHINA_MOBILE("46000", "移动"),
    //定义 枚举  为
    CARRIER_CHINA_UNICOM("46001", "联通"),
    //定义 枚举  为
    CARRIER_CHINA_TELECOM("46003", "电信"),
    ;

    /**
     * 定义编号
     */
    private final String key;
    /**
     * 定义描述
     */
    private final String desc;

    /**
     * 重写枚举方法
     */
    XingYunNewCarrierTypeReqEnum(String key, String desc) {
        this.key = key;
        this.desc = desc;
    }

    /**
     * 调用 match 传参 全局  CarrierTypeEnum
     */
    public static String match(CarrierTypeEnum carrier) {
        //循环
        switch (carrier) {
            //如果是 MOBILE 就返回 移动
            case MOBILE:
                return CARRIER_CHINA_MOBILE.getKey();
            //如果是 UNICOM 就返回 联通
            case UNICOM:
                return CARRIER_CHINA_UNICOM.getKey();
            //如果是 TELECOM 就返回 电信
            case TELECOM:
                return CARRIER_CHINA_TELECOM.getKey();
            //默认返回 未知
            default:
                return UNKNOWN.getKey();
        }
    }
}
