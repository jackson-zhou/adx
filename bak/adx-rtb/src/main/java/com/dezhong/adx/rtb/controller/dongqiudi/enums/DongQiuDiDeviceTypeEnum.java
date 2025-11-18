package com.dezhong.adx.rtb.controller.dongqiudi.enums;

import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;

/**
 * @author by cjf on 2021/05/28.
 */
public enum DongQiuDiDeviceTypeEnum {

    PC(2, "PC"),
    TV(3, "TV"),
    PHONE(4, "手机"),
    TABLET(5, "平板"),
    UNKNOWN(0, "其他");


    private final Integer id;
    private final String desc;


    DongQiuDiDeviceTypeEnum(Integer id, String desc) {
        this.desc = desc;
        this.id = id;
    }

    @JSONField
    public Integer getId() {
        return id;
    }

    @JSONCreator
    public static DongQiuDiDeviceTypeEnum getDongQiuDiDeviceTypeEnum(Integer id) {
        for (DongQiuDiDeviceTypeEnum value : DongQiuDiDeviceTypeEnum.values()) {
            if (value.id.equals(id)) {
                return value;
            }
        }
        return UNKNOWN;
    }

    public static DeviceTypeEnum match(DongQiuDiDeviceTypeEnum deviceType) {
        switch (deviceType) {
            case PHONE:
                return DeviceTypeEnum.PHONE;
            case TABLET:
                return DeviceTypeEnum.TABLET;
            default:
                return DeviceTypeEnum.UNKNOWN;
        }
    }
}
