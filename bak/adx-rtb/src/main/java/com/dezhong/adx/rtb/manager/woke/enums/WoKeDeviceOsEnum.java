package com.dezhong.adx.rtb.manager.woke.enums;

import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import lombok.Getter;

@Getter
public enum WoKeDeviceOsEnum {
    //客户端操作系统  取值：Android、IOS、Others
    ANDROID("Android", "ANDROID"),
    IOS("IOS", "IOS"),
    UNKNOWN("Others", "其他");

    private final String index;
    private final String name;

    WoKeDeviceOsEnum(String index, String name) {
        this.index = index;
        this.name = name;
    }

    public static String match(OsTypeEnum osTypeEnum) {
        switch (osTypeEnum) {
            case ANDROID:
            default:
                return WoKeDeviceOsEnum.ANDROID.getIndex();
            case IOS:
                return WoKeDeviceOsEnum.IOS.getIndex();
            case UNKNOWN:
                return WoKeDeviceOsEnum.UNKNOWN.getIndex();
        }
    }

}
