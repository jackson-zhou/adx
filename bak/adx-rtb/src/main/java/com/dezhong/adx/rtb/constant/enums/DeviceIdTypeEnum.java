package com.dezhong.adx.rtb.constant.enums;

import lombok.Getter;

@Getter
public enum DeviceIdTypeEnum {

    OAID("OAID"),
    IDFA("IDFA"),
    IMEI("IMEI"),
    CAID("CAID"),
    ;


    private final String index;

    DeviceIdTypeEnum(String index) {
        this.index = index;
    }

}
