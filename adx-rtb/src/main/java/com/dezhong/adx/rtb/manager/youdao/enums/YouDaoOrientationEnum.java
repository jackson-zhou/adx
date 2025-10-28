package com.dezhong.adx.rtb.manager.youdao.enums;


import com.dezhong.adx.rtb.constant.enums.OrientationTypeEnum;

/**
 * @author by cjf on 2021/04/14.
 */
public enum YouDaoOrientationEnum {

    UNKNOWN("u","未知"),

    VERTICAL("p","竖屏"),

    HORIZONTAL("l","横屏"),
            ;

    private final String id;
    private final String desc;

    YouDaoOrientationEnum(String id, String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static String match(OrientationTypeEnum orientationTypeEnum) {
        switch (orientationTypeEnum) {
            case HORIZONTAL:
                return HORIZONTAL.id;
            case VERTICAL:
                return VERTICAL.id;
            default:
                return UNKNOWN.id;
        }
    }
}
