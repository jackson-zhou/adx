package com.dezhong.adx.rtb.controller.baidu.enums;

import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.controller.baidu.protobuf.BaiDuRtb;
import com.dezhong.adx.rtb.util.ObjectUtil;

/**
 * @author by Szl on 2022/01/24.
 */
public class BaiDuMatchObject {
    public static OsTypeEnum matchOsType(BaiDuRtb.BidRequest.Mobile.OS os) {
        switch (os) {
            case IOS:
                return OsTypeEnum.IOS;
            case ANDROID:
                return OsTypeEnum.ANDROID;
            default:
                return OsTypeEnum.UNKNOWN;
        }
    }

    public static ConnectionTypeEnum matchConnectionType(BaiDuRtb.BidRequest.Mobile.WirelessNetworkType connectionType) {
        switch (connectionType) {
            case MOBILE_2G:
                return ConnectionTypeEnum.CELL_2G;
            case MOBILE_3G:
                return ConnectionTypeEnum.CELL_3G;
            case MOBILE_4G:
                return ConnectionTypeEnum.CELL_4G;
            case WIFI:
                return ConnectionTypeEnum.WIFI;
            default:
                return ConnectionTypeEnum.CONNECTION_UNKNOWN;
        }
    }

    public static DeviceTypeEnum matchDeviceType(BaiDuRtb.BidRequest.Mobile.MobileDeviceType deviceType){
        switch (deviceType){
            case HIGHEND_PHONE:
                return DeviceTypeEnum.PHONE;
            case TABLET:
                return DeviceTypeEnum.TABLET;
            case SMART_TV:
                return DeviceTypeEnum.TELEVISION;
            default:
                return DeviceTypeEnum.UNKNOWN;
        }
    }

    public static CarrierTypeEnum matchCarrierType(Long carrierType) {
        if (carrierType == 46000) {
            return CarrierTypeEnum.MOBILE;
        } else if (carrierType == 46001) {
            return CarrierTypeEnum.UNICOM;
        } else if (carrierType == 46003) {
            return CarrierTypeEnum.TELECOM;
        }
        return CarrierTypeEnum.UNKNOWN;
    }
}
