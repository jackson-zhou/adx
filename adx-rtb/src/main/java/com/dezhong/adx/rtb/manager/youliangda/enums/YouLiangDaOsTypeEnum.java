package com.dezhong.adx.rtb.manager.youliangda.enums;

import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2021/11/25 18:33
 */
@Getter
public enum YouLiangDaOsTypeEnum {
    //    定义枚举描述 ANDROID 为安卓
    ANDROID(0, "android"),
    //    定义枚举描述 IOS 为苹果
    IOS(1, "ios");

    /** 定义描述 */
    private final String desc;
    private final Integer id;

    //重写
    YouLiangDaOsTypeEnum(Integer id , String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static Integer match(OsTypeEnum osType) {
        switch (osType) {
            case ANDROID:
                return ANDROID.getId();
            case IOS:
                return IOS.getId();
            default:
                return 3;
        }
    }
}
