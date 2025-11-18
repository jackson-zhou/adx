package com.dezhong.adx.rtb.manager.jinyimu.enums;

import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2021/11/25 18:33
 */
@Getter
public enum JinYiMuOsTypeEnum {
    //    定义枚举描述 ANDROID 为安卓
    ANDROID(1, "Android"),
    //    定义枚举描述 IOS 为苹果
    IOS(2, "iOS");

    /** 定义描述 */
    private final String desc;
    private final Integer id;

    //重写
    JinYiMuOsTypeEnum(Integer id , String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static String match(OsTypeEnum osType) {
        switch (osType) {
            case ANDROID:
                return ANDROID.getDesc();
            case IOS:
                return IOS.getDesc();
            default:
                return "Android";
        }
    }
}
