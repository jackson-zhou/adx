package com.dezhong.adx.rtb.constant.enums;

import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;

/**
 * @author by cjf on 2020/03/24.
 */
public enum CarrierTypeEnum  {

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


    CarrierTypeEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    @JSONCreator
    public static CarrierTypeEnum getCarrierType(Integer index) {
        for (CarrierTypeEnum value : CarrierTypeEnum.values()) {
            if (value.index.equals(index)) {
                return value;
            }
        }
        return null;
    }

    public static boolean isValidDefault(CarrierTypeEnum typeEnum) {
        if(CarrierTypeEnum.UNKNOWN.equals(typeEnum)){
            return false;
        }else{
            return true;
        }
    }

}
