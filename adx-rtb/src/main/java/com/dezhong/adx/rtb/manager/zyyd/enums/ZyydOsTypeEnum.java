package com.dezhong.adx.rtb.manager.zyyd.enums;

import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import lombok.Getter;

/**
 * @author by cjf on 2021/05/26.
 */
@Getter
public enum ZyydOsTypeEnum {
    ANDROID(1, "ANDROID"),
    IOS(2, "IOS");

    private final String desc;
    private final Integer id;

    ZyydOsTypeEnum(Integer id, String desc) {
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
                return 1;
        }
    }
}
