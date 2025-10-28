package com.dezhong.adx.rtb.manager.yongqi.enums;

import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2021/11/25 18:33
 */
@Getter
public enum YongQiOsTypeEnum {
    //    定义枚举描述 ANDROID 为安卓
    ANDROID("2", "android"),
    //    定义枚举描述 IOS 为苹果
    IOS("1", "ios"),
    UNKNOWN("0", "其他");

    /**
     * 定义描述
     */
    private final String desc;
    private final String id;

    //重写
    YongQiOsTypeEnum(String id, String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static String match(OsTypeEnum osType) {
        switch (osType) {
            case ANDROID:
                return ANDROID.getId();
            case IOS:
                return IOS.getId();
            default:
                return UNKNOWN.getId();
        }
    }
}
