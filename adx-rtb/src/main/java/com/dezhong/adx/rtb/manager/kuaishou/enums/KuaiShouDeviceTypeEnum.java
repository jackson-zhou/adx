package com.dezhong.adx.rtb.manager.kuaishou.enums;

import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2021/11/25 19:04
 */
@Getter
public enum KuaiShouDeviceTypeEnum {
    PHONE(1, "phone"),
    IPAD(2, "ipad"),
    ANDROIDPHONE(3, "android_phone"),
    ANDROIDIPAD(4, "android_pad"),
    ;

    /**
     * 定义编号
     */
    private final Integer id;
    /**
     * 定义描述
     */
    private final String desc;

    /**
     * 重新枚举方法
     */
    KuaiShouDeviceTypeEnum(Integer id, String desc) {
        this.id = id;
        this.desc = desc;
    }

    /**
     * 调用 match 传参 全局  deviceTypeEnum
     *
     * @return
     */
    public static Integer match(OsTypeEnum osType) {
        switch (osType) {
            case IOS:
                return PHONE.getId();
            case ANDROID:
                return ANDROIDPHONE.getId();
            default:
                return ANDROIDPHONE.getId();
        }
    }
}
