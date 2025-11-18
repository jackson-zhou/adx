package com.dezhong.adx.rtb.controller.hupu.enums;

import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;

/**
 * @author by cjf on 2021/05/28.
 */
public enum HuPuCarrierEnum {


    UNKNOWN("5", "未知"),
    MOBILE("1", "移动"),
    UNICOM("2", "联通"),
    TELECOM("3", "电信"),


    ;


    private final String index;
    private final String name;

    @JSONField
    public String getIndex() {
        return index;
    }


    HuPuCarrierEnum(String index, String name) {
        this.index = index;
        this.name = name;
    }

    @JSONCreator
    public static HuPuCarrierEnum getCarrierType(String index) {
        for (HuPuCarrierEnum value : HuPuCarrierEnum.values()) {
            if (value.index.equals(index)) {
                return value;
            }
        }
        return UNKNOWN;
    }

    public static CarrierTypeEnum match(HuPuCarrierEnum carrier) {
        if(carrier == null){
            return CarrierTypeEnum.UNKNOWN;
        }
        switch (carrier) {
            case MOBILE:
                return CarrierTypeEnum.MOBILE;
            case UNICOM:
                return CarrierTypeEnum.UNICOM;
            case TELECOM:
                return CarrierTypeEnum.TELECOM;
            default:
                return CarrierTypeEnum.UNKNOWN;
        }
    }
}
