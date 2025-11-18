package com.dezhong.adx.rtb.manager.senle.enums;

import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import lombok.Getter;

/**
 * 设备系统类型0：Android； 1：Ios；2：Windows Phone； 3：Others；
 */
@Getter
public enum SenLeOsEnum {
    ANDROID("0","Android"),
    IOS("1","Ios"),
    UNKNOWN("3","Others"),
    ;
    private final String index;
    private final String desc;

    SenLeOsEnum(String index, String desc) {
        this.index = index;
        this.desc = desc;
    }

    public static String match(OsTypeEnum osTypeEnum) {
        switch (osTypeEnum) {
            case UNKNOWN:
                return SenLeOsEnum.UNKNOWN.getIndex();
            case IOS:
                return SenLeOsEnum.IOS.getIndex();
            case ANDROID:
            default:
                return SenLeOsEnum.ANDROID.getIndex();
        }
    }

}
