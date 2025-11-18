package com.dezhong.adx.rtb.controller.dongqiudi.enums;

import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;

/**
 * @author by cjf on 2021/05/28.
 */
public enum DongQiuDiOsEnum {


    ANDROID("android", "ANDROID"),
    IOS("ios", "IOS"),
    UNKNOWN("UNKNOWN", "UNKNOWN"),
    ;


    private final String index;
    private final String name;

    DongQiuDiOsEnum(String index, String name) {
        this.index = index;
        this.name = name;
    }

    @JSONField
    public String getIndex() {
        return index;
    }

    @JSONCreator
    public static DongQiuDiOsEnum getDeviceType(String index) {
        for (DongQiuDiOsEnum value : DongQiuDiOsEnum.values()) {
            if (value.index.equals(index)) {
                return value;
            }
        }
        return UNKNOWN;
    }


    public static OsTypeEnum match(DongQiuDiOsEnum os) {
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
