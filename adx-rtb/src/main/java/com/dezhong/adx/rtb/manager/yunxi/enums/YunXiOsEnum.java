package com.dezhong.adx.rtb.manager.yunxi.enums;

import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import lombok.Getter;

@Getter
public enum YunXiOsEnum {
    ANDROID("android", "ANDROID"),
    IOS("ios", "IOS"),
    ;

    private final String index;
    private final String name;

    YunXiOsEnum(String index, String name) {
        this.index = index;
        this.name = name;
    }

    public static String match(OsTypeEnum osTypeEnum) {
        switch (osTypeEnum) {
            case IOS:
                return YunXiOsEnum.IOS.getIndex();
            case ANDROID:
            default:
                return YunXiOsEnum.ANDROID.getIndex();
        }

    }

}
