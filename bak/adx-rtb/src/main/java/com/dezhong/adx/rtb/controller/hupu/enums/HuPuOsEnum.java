package com.dezhong.adx.rtb.controller.hupu.enums;

import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;

/**
 * @author by cjf on 2021/05/28.
 */
public enum HuPuOsEnum {


    ANDROID("Android", "ANDROID"),
    IOS("ios", "IOS")
    ;


    private final String index;
    private final String name;

    HuPuOsEnum(String index, String name) {
        this.index = index;
        this.name = name;
    }

    @JSONField
    public String getIndex() {
        return index;
    }

    @JSONCreator
    public static HuPuOsEnum getDeviceType(String index) {
        for (HuPuOsEnum value : HuPuOsEnum.values()) {
            if (value.index.equals(index)) {
                return value;
            }
        }
        return ANDROID;
    }


    public static OsTypeEnum match(HuPuOsEnum os) {
        if(os == null){
            return OsTypeEnum.UNKNOWN;
        }
        switch (os) {
            case ANDROID:
                return OsTypeEnum.ANDROID;
            case IOS:
                return OsTypeEnum.IOS;
            default:
                return OsTypeEnum.UNKNOWN;
        }
    }

}
