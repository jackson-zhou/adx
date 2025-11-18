package com.dezhong.adx.rtb.manager.yangyang.enums;

import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import lombok.Getter;

/**
 * @author by wenfang.shen on 2022/10/18
 *
 */
@Getter
public enum YangYangDeviceTypeEnum {

    /*	是	设备类型；0：未知；1：PC；2：苹果手机APP；3：苹果平板APP；4：苹果手机H5；5：苹果平板H5；6：安卓手机APP；7：安卓平板APP；8：安卓手机H5；9：安卓平板H5*/
    UNKNOWN(0, "其他"),
    COMPUTER(1, "电脑"),
    PHONE_IOS(2, "ios手机"),
    TABLET_IOS(3, "ios平板"),
    PHONE_ANDROID(6, "android手机"),
    TABLET_ANDROID(7, "android平板"),
        ;


    private final Integer index;
    private final String name;

    YangYangDeviceTypeEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    public static Integer match(OsTypeEnum osType, DeviceTypeEnum deviceType){
        if (osType == OsTypeEnum.ANDROID) {
            switch (deviceType) {
                case TABLET:
                    return YangYangDeviceTypeEnum.TABLET_ANDROID.getIndex();
                case PHONE:
                default:
                    return YangYangDeviceTypeEnum.PHONE_ANDROID.getIndex();
            }
        }

        if (osType == OsTypeEnum.IOS) {
            switch (deviceType) {
                case TABLET:
                    return YangYangDeviceTypeEnum.TABLET_IOS.getIndex();
                case PHONE:
                default:
                    return YangYangDeviceTypeEnum.PHONE_IOS.getIndex();
            }
        }

        if (deviceType == DeviceTypeEnum.COMPUTER) {
            return YangYangDeviceTypeEnum.COMPUTER.getIndex();
        }
        return YangYangDeviceTypeEnum.PHONE_ANDROID.getIndex();
    }

}
