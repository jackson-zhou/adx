package com.dezhong.adx.rtb.manager.senle.enums;

import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import lombok.Getter;


/**
 * OrientationTypeEnum
 */
@Getter
public enum SenLeDTypeEnum {
    //设备屏幕方向0：未知；1：竖屏；2：横屏

    UNKNOWN("0", "未知"),
    PHONE("1", "手机"),
    TABLET("2", "平板")
    ;



    private final String id;
    private final String desc;

    SenLeDTypeEnum(String id, String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static String match(DeviceTypeEnum deviceTypeEnum) {
        switch (deviceTypeEnum) {
            case TABLET:
                return SenLeDTypeEnum.TABLET.getId();
            case UNKNOWN:
                return SenLeDTypeEnum.UNKNOWN.getId();
            case PHONE:
            default:
                return SenLeDTypeEnum.PHONE.getId();

        }
    }

}
