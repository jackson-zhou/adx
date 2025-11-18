package com.dezhong.adx.rtb.controller.dongqiudi.enums;

import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;

/**
 * @author by cjf on 2021/05/28.
 */
public enum DongQiuDiCarrierEnum {


    UNKNOWN(0, "未知"),
    MOBILE(46000, "移动"),
    UNICOM(46001, "联通"),
    TELECOM(46003, "电信"),


    ;


    private final Integer index;
    private final String name;

    @JSONField
    public Integer getIndex() {
        return index;
    }


    DongQiuDiCarrierEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    @JSONCreator
    public static DongQiuDiCarrierEnum getCarrierType(Integer index) {
        for (DongQiuDiCarrierEnum value : DongQiuDiCarrierEnum.values()) {
            if (value.index.equals(index)) {
                return value;
            }
        }
        return UNKNOWN;
    }

    public static CarrierTypeEnum match(DongQiuDiCarrierEnum carrier) {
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
