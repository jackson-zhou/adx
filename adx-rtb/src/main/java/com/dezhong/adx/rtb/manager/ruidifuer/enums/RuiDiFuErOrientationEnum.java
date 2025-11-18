package com.dezhong.adx.rtb.manager.ruidifuer.enums;

import com.dezhong.adx.rtb.constant.enums.OrientationTypeEnum;
import lombok.Getter;

@Getter
public enum RuiDiFuErOrientationEnum {
    //选填	设备横竖屏，默认为竖屏 1：横屏，2：竖屏	1
    VERTICAL(1, "竖屏"),
    HORIZONTAL(2, "横屏"),
    ;


    private final Integer id;
    private final String desc;

    RuiDiFuErOrientationEnum(Integer id, String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static Integer match(OrientationTypeEnum orientationType) {
        switch (orientationType) {
            case HORIZONTAL:
                return RuiDiFuErOrientationEnum.HORIZONTAL.getId();
            case VERTICAL:
            default:
                return RuiDiFuErOrientationEnum.VERTICAL.getId();
        }
    }

}
