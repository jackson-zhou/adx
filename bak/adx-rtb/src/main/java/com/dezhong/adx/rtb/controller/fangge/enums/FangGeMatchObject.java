package com.dezhong.adx.rtb.controller.fangge.enums;

import com.dezhong.adx.rtb.constant.enums.*;
import com.dezhong.adx.rtb.util.ObjectUtil;

/**
 * @author by Szl on 2022/01/24.
 */
public class FangGeMatchObject {
    public static DeviceTypeEnum matchDeviceType(Integer deviceType) {
        switch (deviceType) {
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

    public static OrientationTypeEnum matchOrientation(Integer orientation) {
        if (ObjectUtil.isNotEmpty(orientation) && orientation == 1) {
            return OrientationTypeEnum.VERTICAL;
        }
        return OrientationTypeEnum.HORIZONTAL;
    }

    public static CarrierTypeEnum carrierType(Integer carrierType) {
        if (ObjectUtil.isEmpty(carrierType)) {
            return CarrierTypeEnum.UNKNOWN;
        }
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

    public static ConnectionTypeEnum matchConnectionType(Integer connectionType) {
        if (ObjectUtil.isEmpty(connectionType)) {
            return ConnectionTypeEnum.CONNECTION_UNKNOWN;
        }
        switch (connectionType) {
            case 2:
                return ConnectionTypeEnum.WIFI;
            case 4:
                return ConnectionTypeEnum.CELL_2G;
            case 5:
                return ConnectionTypeEnum.CELL_3G;
            case 6:
                return ConnectionTypeEnum.CELL_4G;
            case 7:
                return ConnectionTypeEnum.CELL_5G;
            case 1:
                return ConnectionTypeEnum.ETHERNET;
            case 3:
                return ConnectionTypeEnum.CELL_UNKNOWN;
            default:
                return ConnectionTypeEnum.CONNECTION_UNKNOWN;
        }
    }

    public static OsTypeEnum matchOsType(Integer os) {
        if (ObjectUtil.isEmpty(os)) {
            return OsTypeEnum.UNKNOWN;
        }
        switch (os) {
            case 1:
                return OsTypeEnum.IOS;
            case 2:
                return OsTypeEnum.ANDROID;
            default:
                return OsTypeEnum.UNKNOWN;
        }
    }


    private static Integer matchSlotType(Integer slotType){
        switch (slotType){
            case 5:
                return 1;
            case 6:
                return 2;
            case 7:
                return 3;
            case 8:
                return 4;
            default:
                return 5;
        }
    }
}
