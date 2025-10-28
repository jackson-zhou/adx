package com.dezhong.adx.rtb.manager.ruidifuer.enums;

import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import lombok.Getter;

@Getter
public enum RuiDiFuErDeviceTypeEnum {
    /*	必填	设备类型 1：手机(含iTouch) 2：平板 3：智能电视 4：户外屏幕	1*/
    PHONE(1, "手机"),
    TABLET(2, "平板"),
    TELEVISION(3, "智能电视"),
    OUTDOOR_SCREEN(4, "户外屏幕"),
    ;


    private final Integer index;
    private final String name;

    RuiDiFuErDeviceTypeEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    public static Integer match(DeviceTypeEnum deviceTypeEnum) {
        switch (deviceTypeEnum) {
            case TABLET:
                return RuiDiFuErDeviceTypeEnum.TABLET.getIndex();
            case TELEVISION:
                return RuiDiFuErDeviceTypeEnum.TELEVISION.getIndex();
            case PHONE:
            default:
                return RuiDiFuErDeviceTypeEnum.PHONE.getIndex();
        }
    }

}
