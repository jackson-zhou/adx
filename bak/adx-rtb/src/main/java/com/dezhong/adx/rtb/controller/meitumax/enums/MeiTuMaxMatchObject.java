package com.dezhong.adx.rtb.controller.meitumax.enums;

import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.controller.meitumax.protobuf.MeiTuMaxRtb;

/**
 * @author by Szl on 2022/01/24.
 */
public class MeiTuMaxMatchObject {
    public static ConnectionTypeEnum matchConnectionType(MeiTuMaxRtb.ConnectionType connection){
        switch (connection){
            case ETHERNET:
                return ConnectionTypeEnum.ETHERNET;
            case WIFI:
                return ConnectionTypeEnum.WIFI;
            case CELL_UNKNOWN:
                return ConnectionTypeEnum.CELL_UNKNOWN;
            case CELL_2G:
                return ConnectionTypeEnum.CELL_2G;
            case CELL_3G:
                return ConnectionTypeEnum.CELL_3G;
            case CELL_4G:
                return ConnectionTypeEnum.CELL_4G;
            default:
                return ConnectionTypeEnum.CONNECTION_UNKNOWN;
        }
    }

    public static CarrierTypeEnum matchCarrierType(String carrier){
        switch (carrier){
            case "46000":
                return CarrierTypeEnum.MOBILE;
            case "46001":
                return CarrierTypeEnum.UNICOM;
            case "46002":
                return CarrierTypeEnum.TELECOM;
            default:
                return CarrierTypeEnum.UNKNOWN;
        }
    }

    public static DeviceTypeEnum matchDeviceType(Integer deviceType){
        switch (deviceType){
            case 1:
            case 5:
                return DeviceTypeEnum.TABLET;
            case 2:
                return DeviceTypeEnum.COMPUTER;
            case 3:
                return DeviceTypeEnum.TELEVISION;
            case 4:
                return DeviceTypeEnum.PHONE;
            default:
                return DeviceTypeEnum.UNKNOWN;
        }
    }

    public static OsTypeEnum matchOsType(String os){
        if ("android".equalsIgnoreCase(os)) {
            return OsTypeEnum.ANDROID;
        }else if ("iOS".equalsIgnoreCase(os)){
            return OsTypeEnum.IOS;
        }
        return OsTypeEnum.UNKNOWN;
    }
}
