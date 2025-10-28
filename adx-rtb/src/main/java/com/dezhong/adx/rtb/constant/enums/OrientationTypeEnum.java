package com.dezhong.adx.rtb.constant.enums;

import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;

public enum OrientationTypeEnum {

    UNKNOWN(0, "未知"),
    VERTICAL(1, "竖屏"),
    HORIZONTAL(2, "横屏"),
    ;


    private final Integer id;
    private final String desc;

    OrientationTypeEnum(Integer id, String desc) {
        this.id = id;
        this.desc = desc;
    }

    @JSONField
    public Integer getId() {
        return id;
    }


    @JSONCreator
    public static OrientationTypeEnum getOrientationType(Integer id) {
        for (OrientationTypeEnum value : OrientationTypeEnum.values()) {
            if (value.id.equals(id)) {
                return value;
            }
        }
        return UNKNOWN;
    }

}
