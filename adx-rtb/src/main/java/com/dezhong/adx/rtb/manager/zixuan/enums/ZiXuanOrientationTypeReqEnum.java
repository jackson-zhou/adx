package com.dezhong.adx.rtb.manager.zixuan.enums;

import com.dezhong.adx.rtb.constant.enums.OrientationTypeEnum;
import lombok.Getter;

/**
 * @author by cjf on 2021/03/30.
 */
@Getter
public enum ZiXuanOrientationTypeReqEnum {


    VERTICAL(1, "竖屏"),
    HORIZONTAL(2, "横屏"),
            ;


    private final Integer id;
    private final String desc;


    ZiXuanOrientationTypeReqEnum(Integer id, String desc) {
        this.desc = desc;
        this.id = id;
    }

    public static Integer match(OrientationTypeEnum orientationType) {
        switch (orientationType) {
            case VERTICAL:
                return VERTICAL.getId();
            case HORIZONTAL:
                return HORIZONTAL.getId();
            default:
                return 0;
        }
    }
}
