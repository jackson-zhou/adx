package com.adx.rtb.domain.dsp.adapter.duomeng.enums;

import lombok.Getter;

/**
 * 多盟屏幕方向枚举
 */
@Getter
public enum DuoMengOrientationEnum {
    UNKNOWN(0, "未知"),
    VERTICAL(1, "竖屏"),
    HORIZONTAL(2, "横屏");

    private final Integer id;
    private final String desc;

    DuoMengOrientationEnum(Integer id, String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static Integer match(String orientation) {
        if (orientation == null) {
            return UNKNOWN.getId();
        }
        String orLower = orientation.toLowerCase();
        if (orLower.contains("vertical") || orLower.contains("竖")) {
            return VERTICAL.getId();
        } else if (orLower.contains("horizontal") || orLower.contains("横")) {
            return HORIZONTAL.getId();
        }
        return UNKNOWN.getId();
    }
}

