package com.dezhong.adx.rtb.manager.kuaishou.enums;

import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2021/11/25 18:33
 */
@Getter
public enum KuaiShouOsTypeEnum {

    UNKNOWN(0, "未知"),
    //    定义枚举描述 ANDROID 为安卓
    IOS(2, "IOS"),
    //    定义枚举描述 IOS 为苹果
    ANDROID(1, "Android");

    /** 定义描述 */
    private final String desc;
    private final Integer id;

    //重写
    KuaiShouOsTypeEnum(Integer id , String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static Integer match(OsTypeEnum osType) {
        switch (osType){
            case IOS:
                return IOS.getId();
            case ANDROID:
                return ANDROID.getId();
            default:
                return UNKNOWN.getId();
        }
    }
}
