package com.adx.rtb.domain.dsp.adapter.duomeng.enums;

import lombok.Getter;

/**
 * 多盟操作系统类型枚举
 */
@Getter
public enum DuoMengOsTypeEnum {
    ANDROID(1, "android"),
    IOS(2, "ios");

    private final Integer id;
    private final String desc;

    DuoMengOsTypeEnum(Integer id, String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static Integer match(String os) {
        if (os == null) {
            return ANDROID.getId();
        }
        String osLower = os.toLowerCase();
        if (osLower.contains("ios")) {
            return IOS.getId();
        }
        return ANDROID.getId();
    }
}

