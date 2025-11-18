package com.adx.rtb.domain.dsp.adapter.duomeng.enums;

import lombok.Getter;

/**
 * 多盟设备类型枚举
 */
@Getter
public enum DuoMengDeviceTypeEnum {
    PHONE(0, "phone"),
    TABLET(1, "pad");

    private final Integer id;
    private final String desc;

    DuoMengDeviceTypeEnum(Integer id, String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static Integer match(String deviceType) {
        if (deviceType == null) {
            return PHONE.getId();
        }
        String dtLower = deviceType.toLowerCase();
        if (dtLower.contains("tablet") || dtLower.contains("pad")) {
            return TABLET.getId();
        }
        return PHONE.getId();
    }
}

