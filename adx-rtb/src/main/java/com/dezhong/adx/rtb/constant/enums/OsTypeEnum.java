package com.dezhong.adx.rtb.constant.enums;

import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;

public enum OsTypeEnum {

    ANDROID("ANDROID", "ANDROID"),
    IOS("IOS", "IOS"),
    UNKNOWN("UNKNOWN", "其他"),
    ;


    private final String index;
    private final String name;

    OsTypeEnum(String index, String name) {
        this.index = index;
        this.name = name;
    }

    @JSONField
    public String getIndex() {
        return index;
    }

    @JSONCreator
    public static OsTypeEnum getDeviceType(String index) {
        for (OsTypeEnum value : OsTypeEnum.values()) {
            if (value.index.equals(index)) {
                return value;
            }
        }
        return null;
    }

    public static boolean isValidDefault(OsTypeEnum typeEnum) {
        if(OsTypeEnum.UNKNOWN.equals(typeEnum)){
            return false;
        }else{
            return true;
        }
    }
}
