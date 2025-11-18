package com.dezhong.adx.rtb.manager.jugao.enums;

public enum JuGaoDeviceTypeReqEnum {

    UNKNOWN("未知", 0),
    PHONE("⼿机设备", 1),
    TABLET("平板设备", 2),
    ;
    private final String desc;
    private final Integer id;

    JuGaoDeviceTypeReqEnum(String desc, Integer id) {
        this.desc = desc;
        this.id = id;
    }
}
