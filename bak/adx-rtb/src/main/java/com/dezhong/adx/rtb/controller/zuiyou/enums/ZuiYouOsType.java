package com.dezhong.adx.rtb.controller.zuiyou.enums;

import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.controller.zuiyou.protobuf.ZuiyouRtb;

/**
 * @author Szl
 * @date 2021/12/16 19:01
 */
public enum ZuiYouOsType {
    ;

    public static OsTypeEnum match(ZuiyouRtb.RtbRequest.Device.OsType osType) {
        switch (osType) {
            case ANDROID:
                return OsTypeEnum.ANDROID;
            case IOS:
                return OsTypeEnum.IOS;
            default:
                return OsTypeEnum.UNKNOWN;
        }
    }
}
