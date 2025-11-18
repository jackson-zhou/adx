package com.dezhong.adx.rtb.manager.yunxi.enums;

import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import lombok.Getter;

@Getter
public enum YunXiDeviceTypeEnum {
    UNKNOWN(0, "未知"),
    PHONE(2, "手机(phone)"),
    TABLET(1, "平板(tablet)"),
    TELEVISION(4, "tv"),
    COMPUTER(3, "pc"),
    ;

    private final Integer index;
    private final String name;

    YunXiDeviceTypeEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    public static Integer match(DeviceTypeEnum deviceTypeEnum){
        switch (deviceTypeEnum){
            case UNKNOWN:
                return YunXiDeviceTypeEnum.UNKNOWN.getIndex();
            case TABLET:
                return YunXiDeviceTypeEnum.TABLET.getIndex();
            case TELEVISION:
                return YunXiDeviceTypeEnum.TELEVISION.getIndex();
            case COMPUTER:
                return YunXiDeviceTypeEnum.COMPUTER.getIndex();
            case PHONE:
            default:
                return YunXiDeviceTypeEnum.PHONE.getIndex();
        }

    }
}
