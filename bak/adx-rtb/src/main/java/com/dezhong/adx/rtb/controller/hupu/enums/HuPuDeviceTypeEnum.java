package com.dezhong.adx.rtb.controller.hupu.enums;

import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;

/**
 * @author by cjf on 2021/05/28.
 */
public enum HuPuDeviceTypeEnum {

    PHONE(0, "手机"),
    TABLET(1, "平板")

    ;

    private final Integer id;
    private final String desc;


    HuPuDeviceTypeEnum(Integer id, String desc) {
        this.desc = desc;
        this.id = id;
    }

    @JSONField
    public Integer getId() {
        return id;
    }

    @JSONCreator
    public static HuPuDeviceTypeEnum getHuPuDeviceTypeEnum(Integer id) {
        for (HuPuDeviceTypeEnum value : HuPuDeviceTypeEnum.values()) {
            if (value.id.equals(id)) {
                return value;
            }
        }
        return PHONE;
    }

    public static DeviceTypeEnum match(HuPuDeviceTypeEnum deviceType) {
        if(deviceType == null){
            return DeviceTypeEnum.UNKNOWN;
        }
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
