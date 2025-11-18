package com.dezhong.adx.rtb.manager.yueke.enums;

import lombok.Getter;

@Getter
public enum YueKeDeviceTypeEnum {
    UNKNOWN(0, "未知"),
    PHONE(1, "手机"),
    TABLET(2, "平板"),
    TELEVISION(3, "电视"),
    COMPUTER(4, "电脑"),
    ;


    private final Integer index;
    private final String name;

    YueKeDeviceTypeEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

}
