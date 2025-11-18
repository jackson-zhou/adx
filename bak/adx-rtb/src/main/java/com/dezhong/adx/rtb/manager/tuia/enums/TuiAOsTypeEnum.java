package com.dezhong.adx.rtb.manager.tuia.enums;

import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import lombok.Getter;

@Getter
public enum TuiAOsTypeEnum {
    //设备操作系统(Android,iOS,WP,Others) 四种
    ANDROID("Android","ANDROID"),
    IOS("iOS","IOS"),
    WP("WP","WP"),
    OTHERS("Others","其他");
    private final String index;
    private final String name;

    TuiAOsTypeEnum(String index, String name) {
        this.index = index;
        this.name = name;
    }

    public static String match(OsTypeEnum osTypeEnum) {
        switch (osTypeEnum) {
            case IOS:
                return TuiAOsTypeEnum.IOS.getIndex();
            case ANDROID:
                return TuiAOsTypeEnum.ANDROID.getIndex();
            default:
                return TuiAOsTypeEnum.OTHERS.getIndex();
        }
    }
}
