package com.dezhong.adx.rtb.manager.zuiyou.enums;

import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.manager.yidianzixun.protobuf.YizxRtb;
import com.dezhong.adx.rtb.manager.zuiyou.protobuf.ZuiYouRtb;

/**
 * @author by Szl on 2022/01/24.
 */
public class ZuiYouMatchObject {


    public static ZuiYouRtb.VulcanRequest.Device.DeviceType matchDeviceType(DeviceTypeEnum devicetype) {
        if (devicetype == null){
            return ZuiYouRtb.VulcanRequest.Device.DeviceType.DEVICE_UNKNOWN;
        }
        switch (devicetype) {
            case PHONE:
                return ZuiYouRtb.VulcanRequest.Device.DeviceType.PHONE;
            case TABLET:
                return ZuiYouRtb.VulcanRequest.Device.DeviceType.TABLET;
            default:
                return ZuiYouRtb.VulcanRequest.Device.DeviceType.DEVICE_UNKNOWN;
        }

    }


    public static ZuiYouRtb.VulcanRequest.Device.OsType matchOsType(OsTypeEnum osTypeEnum){
        if (osTypeEnum == null){
            return ZuiYouRtb.VulcanRequest.Device.OsType.OS_UNKNOWN;
        }
        switch (osTypeEnum){
            case ANDROID:
                return ZuiYouRtb.VulcanRequest.Device.OsType.ANDROID;
            case IOS:
                return ZuiYouRtb.VulcanRequest.Device.OsType.IOS;
            default:
                return ZuiYouRtb.VulcanRequest.Device.OsType.OS_UNKNOWN;
        }
    }

    public static ZuiYouRtb.VulcanRequest.Device.ConnectionType matchConnectionType(ConnectionTypeEnum connectiontype) {
        if (connectiontype == null){
            return ZuiYouRtb.VulcanRequest.Device.ConnectionType.CONN_UNKNOWN;
        }
        switch (connectiontype) {
            case CELL_2G:
                return ZuiYouRtb.VulcanRequest.Device.ConnectionType.MOBILE_2G;
            case CELL_3G:
                return ZuiYouRtb.VulcanRequest.Device.ConnectionType.MOBILE_3G;
            case CELL_4G:
                return ZuiYouRtb.VulcanRequest.Device.ConnectionType.MOBILE_4G;
            case CELL_5G:
                return ZuiYouRtb.VulcanRequest.Device.ConnectionType.MOBILE_5G;
            case WIFI:
                return ZuiYouRtb.VulcanRequest.Device.ConnectionType.WIFI;
            default:
                return ZuiYouRtb.VulcanRequest.Device.ConnectionType.CONN_UNKNOWN;
        }
    }

    public static ZuiYouRtb.VulcanRequest.Device.CarrierType matchCarrierType(CarrierTypeEnum carrier) {
        if (carrier == null){
            return ZuiYouRtb.VulcanRequest.Device.CarrierType.CARRIER_UNKNOWN;
        }
        switch (carrier) {
            case MOBILE:
                return ZuiYouRtb.VulcanRequest.Device.CarrierType.MOBILE;
            case TELECOM:
                return ZuiYouRtb.VulcanRequest.Device.CarrierType.TELECOM;
            case UNICOM:
                return ZuiYouRtb.VulcanRequest.Device.CarrierType.UNICOM;
            default:
                return ZuiYouRtb.VulcanRequest.Device.CarrierType.CARRIER_UNKNOWN;
        }
    }

    public static ZuiYouRtb.VulcanRequest.User.Gender matchGender(String gender){
        if (gender == null){
            return ZuiYouRtb.VulcanRequest.User.Gender.UNKNOWN;
        }
        switch (gender) {
            case "M":
                return ZuiYouRtb.VulcanRequest.User.Gender.MALE;
            case "F":
                return ZuiYouRtb.VulcanRequest.User.Gender.FEMALE;
            default:
                return ZuiYouRtb.VulcanRequest.User.Gender.UNKNOWN;
        }
    }

    public static ZuiYouRtb.VulcanRequest.Adslot.AdType matchAdType(Integer adType){
        if (adType.equals(4)){
            return ZuiYouRtb.VulcanRequest.Adslot.AdType.NATIVE;
        }
        return ZuiYouRtb.VulcanRequest.Adslot.AdType.SPLASH;
    }

    public static ZuiYouRtb.VulcanRequest.Adslot.MaterialType matchMaterialType(){
        return ZuiYouRtb.VulcanRequest.Adslot.MaterialType.ONE_IMG;
    }
}
