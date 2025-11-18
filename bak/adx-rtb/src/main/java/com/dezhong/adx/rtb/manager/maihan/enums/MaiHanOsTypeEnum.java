package com.dezhong.adx.rtb.manager.maihan.enums;

import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import lombok.Getter;

@Getter
public enum MaiHanOsTypeEnum {
    //ios android
    ANDROID("android", "ANDROID"),
    IOS("ios", "IOS")
    ;


    private final String index;
    private final String name;

    MaiHanOsTypeEnum(String index, String name) {
        this.index = index;
        this.name = name;
    }

    public static String match(OsTypeEnum osTypeEnum) {
        switch (osTypeEnum) {
            case IOS:
                return MaiHanOsTypeEnum.IOS.getIndex();
            case ANDROID:
            default:
                return MaiHanOsTypeEnum.ANDROID.getIndex();
        }
    }


}
