package com.dezhong.adx.rtb.manager.woke.enums;

import com.dezhong.adx.rtb.constant.enums.OrientationTypeEnum;
import lombok.Getter;

@Getter
public enum WoKeOrientationTypeEnum {
    //屏幕方向，取值：  0–竖屏  1–横屏
    VERTICAL("0", "竖屏"),
    HORIZONTAL("1", "横屏"),
    ;

    private final String id;
    private final String desc;

    WoKeOrientationTypeEnum(String id, String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static String match(OrientationTypeEnum orientationTypeEnum){
        switch (orientationTypeEnum){
            case VERTICAL:
            default:
                return WoKeOrientationTypeEnum.VERTICAL.getId();
            case HORIZONTAL:
                return WoKeOrientationTypeEnum.HORIZONTAL.getId();
        }
    }
}
