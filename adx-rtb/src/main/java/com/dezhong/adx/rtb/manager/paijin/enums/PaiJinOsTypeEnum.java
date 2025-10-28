package com.dezhong.adx.rtb.manager.paijin.enums;

import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2021/11/25 18:33
 */
@Getter
public enum PaiJinOsTypeEnum {
    //    定义枚举描述 ANDROID 为安卓
    ANDROID(1, "android"),
    //    定义枚举描述 IOS 为苹果
    IOS(2, "ios");

    /** 定义描述 */
    private final String desc;
    private final Integer id;

    //重写
    PaiJinOsTypeEnum(Integer id , String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static Integer match(OsTypeEnum osType) {
        if (OsTypeEnum.ANDROID.equals(osType)){
            return 1;
        }
        return 2;
    }
}
