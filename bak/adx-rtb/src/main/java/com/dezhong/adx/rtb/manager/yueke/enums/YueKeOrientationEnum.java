package com.dezhong.adx.rtb.manager.yueke.enums;

import com.dezhong.adx.rtb.constant.enums.OrientationTypeEnum;
import lombok.Getter;

@Getter
public enum YueKeOrientationEnum {
    // 屏幕方向 0:竖屏 1:横屏
    VERTICAL(0, "竖屏"),
    HORIZONTAL(1, "横屏"),
    ;

    private final Integer id;
    private final String desc;

    YueKeOrientationEnum(Integer id, String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static Integer match(OrientationTypeEnum orientationType){
        switch (orientationType){
            case HORIZONTAL:
                return YueKeOrientationEnum.HORIZONTAL.getId();
            case VERTICAL:
            default:
                return YueKeOrientationEnum.VERTICAL.getId();
        }
    }
}
