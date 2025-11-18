package com.dezhong.adx.rtb.controller.dongqiudi.enums;

import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.dezhong.adx.rtb.constant.enums.OrientationTypeEnum;

/**
 * @author by cjf on 2021/05/28.
 */
public enum DongQiuDiOrientationTypeEnum {


    UNKNOWN(-1, "未知"),
    VERTICAL(0, "竖屏"),
    HORIZONTAL(1, "横屏"),
    ;


    private final Integer id;
    private final String desc;

    DongQiuDiOrientationTypeEnum(Integer id, String desc) {
        this.id = id;
        this.desc = desc;
    }

    @JSONField
    public Integer getId() {
        return id;
    }


    @JSONCreator
    public static DongQiuDiOrientationTypeEnum getOrientationType(Integer id) {
        for (DongQiuDiOrientationTypeEnum value : DongQiuDiOrientationTypeEnum.values()) {
            if (value.id.equals(id)) {
                return value;
            }
        }
        return UNKNOWN;
    }

    public static OrientationTypeEnum match(DongQiuDiOrientationTypeEnum orientationType) {
        switch (orientationType) {
            case VERTICAL:
                return OrientationTypeEnum.VERTICAL;
            case HORIZONTAL:
                return OrientationTypeEnum.HORIZONTAL;
            default:
                return OrientationTypeEnum.UNKNOWN;
        }
    }

}
