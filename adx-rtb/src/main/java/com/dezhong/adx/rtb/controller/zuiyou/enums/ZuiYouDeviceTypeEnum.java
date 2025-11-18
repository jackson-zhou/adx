package com.dezhong.adx.rtb.controller.zuiyou.enums;

import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import com.dezhong.adx.rtb.controller.zuiyou.protobuf.ZuiyouRtb;

/**
 * @author Szl
 * @date 2021/12/16 18:53
 */

public enum ZuiYouDeviceTypeEnum {
    ;

    public static DeviceTypeEnum match(ZuiyouRtb.RtbRequest.Device.DeviceType deviceType) {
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
