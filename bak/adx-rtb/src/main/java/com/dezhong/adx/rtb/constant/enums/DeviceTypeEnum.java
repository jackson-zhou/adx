package com.dezhong.adx.rtb.constant.enums;

import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;

public enum DeviceTypeEnum {

    UNKNOWN(0, "其他"),
    PHONE(1, "手机"),
    TABLET(2, "平板"),
    TELEVISION(3, "电视"),
    COMPUTER(4, "电脑"),
    ;


    private final Integer index;
    private final String name;

    DeviceTypeEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    @JSONField
    public Integer getIndex() {
        return index;
    }

    @JSONCreator
    public static DeviceTypeEnum getDeviceType(Integer index) {
        for (DeviceTypeEnum value : DeviceTypeEnum.values()) {
            if (value.index.equals(index)) {
                return value;
            }
        }
        return null;
    }


    public static boolean isValidDefault(DeviceTypeEnum typeEnum) {
        if(DeviceTypeEnum.UNKNOWN.equals(typeEnum)){
            return false;
        }else{
            return true;
        }
    }

}
