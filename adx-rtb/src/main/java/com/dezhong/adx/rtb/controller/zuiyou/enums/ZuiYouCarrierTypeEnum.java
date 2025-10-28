package com.dezhong.adx.rtb.controller.zuiyou.enums;

import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import com.dezhong.adx.rtb.controller.zuiyou.protobuf.ZuiyouRtb;

/**
 * @author Szl
 * @date 2021/12/16 19:42
 */
public enum ZuiYouCarrierTypeEnum {
    ;

    public static CarrierTypeEnum match(ZuiyouRtb.RtbRequest.Device.CarrierType carrierType) {
        switch (carrierType) {
            case MOBILE:
                return CarrierTypeEnum.MOBILE;
            case UNICOM:
                return CarrierTypeEnum.UNICOM;
            case TELECOM:
                return CarrierTypeEnum.TELECOM;
            default:
                return CarrierTypeEnum.UNKNOWN;
        }
    }
}
