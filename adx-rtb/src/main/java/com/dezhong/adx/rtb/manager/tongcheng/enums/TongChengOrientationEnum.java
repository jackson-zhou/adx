package com.dezhong.adx.rtb.manager.tongcheng.enums;


import com.dezhong.adx.rtb.constant.enums.OrientationTypeEnum;

/**
 * @author by cjf on 2021/04/14.
 */
public enum TongChengOrientationEnum {
    UNKNOWN(0, "未知"),
    VERTICAL(1,"竖屏"),
    HORIZONTAL(2,"横屏"),
            ;

    private final Integer id;
    private final String desc;

    TongChengOrientationEnum(Integer id, String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static Integer match(OrientationTypeEnum orientationTypeEnum) {
        switch (orientationTypeEnum){
            case VERTICAL:
                return VERTICAL.id;
            case HORIZONTAL:
                return HORIZONTAL.id;
            default:
                return UNKNOWN.id;
        }
    }
}
