package com.dezhong.adx.rtb.controller.sanliuling.enums;

import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.util.ObjectUtil;

/**
 * @author by Szl on 2022/01/24.
 */
public class SanLiuLingMatchObject {
    public static OsTypeEnum matchOsType(String os) {
        if (ObjectUtil.isEmpty(os)) {
            return OsTypeEnum.UNKNOWN;
        }
        switch (os) {
            case "ios":
                return OsTypeEnum.IOS;
            case "android":
                return OsTypeEnum.ANDROID;
            default:
                return OsTypeEnum.UNKNOWN;
        }
    }

    public static ConnectionTypeEnum matchConnectionType(Integer connectionType) {
        switch (connectionType) {
            case 2:
                return ConnectionTypeEnum.CELL_2G;
            case 3:
                return ConnectionTypeEnum.CELL_3G;
            case 4:
                return ConnectionTypeEnum.CELL_4G;
            case 5:
                return ConnectionTypeEnum.CELL_5G;
            case 6:
                return ConnectionTypeEnum.WIFI;
            default:
                return ConnectionTypeEnum.CONNECTION_UNKNOWN;
        }
    }

    public static DeviceTypeEnum matchDeviceType(Integer deviceType){
        switch (deviceType){
            case 1:
                return DeviceTypeEnum.PHONE;
            case 2:
                return DeviceTypeEnum.TABLET;
            case 4:
                return DeviceTypeEnum.TELEVISION;
            default:
                return DeviceTypeEnum.UNKNOWN;
        }
    }

    public static CarrierTypeEnum matchCarrierType(Integer carrierType) {
        switch (carrierType) {
            case 1:
                return CarrierTypeEnum.MOBILE;
            case 2:
                return CarrierTypeEnum.UNICOM;
            case 3:
                return CarrierTypeEnum.TELECOM;
            default:
                return CarrierTypeEnum.UNKNOWN;
        }
    }

    public static Integer matchAdType(Integer adType){
        switch (adType){
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 1;
            case 5:
                return 6;
            default:
                return 9;
        }
    }
}
