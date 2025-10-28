package com.dezhong.adx.rtb.manager.tongcheng.enums;

import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2021/11/25 18:33
 */
@Getter
public enum TongChengOsTypeEnum {
    //    定义枚举描述 ANDROID 为安卓
    IOS("1", "ios"),
    //    定义枚举描述 IOS 为苹果
    ANDROID("2", "android");

    /** 定义描述 */
    private final String desc;
    private final String id;

    //重写
    TongChengOsTypeEnum(String id , String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static String match(OsTypeEnum osType) {
        if (osType == OsTypeEnum.IOS) {
            return IOS.getDesc();
        }
        return ANDROID.getDesc();
    }
}
