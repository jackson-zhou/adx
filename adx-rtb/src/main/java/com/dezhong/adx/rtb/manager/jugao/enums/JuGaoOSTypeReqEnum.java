package com.dezhong.adx.rtb.manager.jugao.enums;

import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import lombok.Getter;

/**
 * @author by cjf on 2021/03/17.
 */
@Getter
public enum JuGaoOSTypeReqEnum {

    IOS("Apple移动设备的操作系统", 1),
    ANDROID("Android操作系统", 0),
    UNKNOWN("未知", 3),
    ;
    private final String desc;
    private final Integer id;

    JuGaoOSTypeReqEnum(String desc, Integer id) {
        this.desc = desc;
        this.id = id;
    }

    public static Integer match(OsTypeEnum osTypeEnum) {
        switch (osTypeEnum) {
            case IOS:
                return IOS.getId();
            case ANDROID:
                return ANDROID.getId();
            default:
                return UNKNOWN.getId();
        }
    }
}
