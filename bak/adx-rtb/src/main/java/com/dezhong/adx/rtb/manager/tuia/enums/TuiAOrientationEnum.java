package com.dezhong.adx.rtb.manager.tuia.enums;

import com.dezhong.adx.rtb.constant.enums.OrientationTypeEnum;
import lombok.Getter;

@Getter
public enum TuiAOrientationEnum {
    UNKNOWN("-1","未知"),
    HORIZONTAL("1","横屏"),
    VERTICAL("0","竖屏");
    private final String index;
    private final String name;

    TuiAOrientationEnum(String index, String name) {
        this.index = index;
        this.name = name;
    }

    public static String match(OrientationTypeEnum orientationType) {
        switch (orientationType) {
            case HORIZONTAL:
                return TuiAOrientationEnum.HORIZONTAL.getIndex();
            case VERTICAL:
                return TuiAOrientationEnum.VERTICAL.getIndex();
            default:
                return TuiAOrientationEnum.UNKNOWN.getIndex();
        }
    }

}