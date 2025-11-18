package com.dezhong.adx.rtb.manager.yidianzixun;

import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import com.dezhong.adx.rtb.manager.yidianzixun.protobuf.YizxRtb;

/**
 * @author by cjf on 2021/08/10.
 */
public class YdzxMatchObject {


    public static int matchDeviceType(DeviceTypeEnum devicetype) {
        switch (devicetype) {
            case PHONE:
                return YizxRtb.DeviceType.DT_PHONE.getNumber();
            case TABLET:
                return YizxRtb.DeviceType.DT_PAD.getNumber();
            default:
                return YizxRtb.DeviceType.DT_UNKNOWN.getNumber();
        }

    }


    public static int matchConnectionType(ConnectionTypeEnum connectiontype) {
        switch (connectiontype) {
            case CELL_2G:
                return YizxRtb.ConnectionType.CT_CELLULAR_2G.getNumber();
            case CELL_3G:
                return YizxRtb.ConnectionType.CT_CELLULAR_3G.getNumber();
            case CELL_4G:
                return YizxRtb.ConnectionType.CT_CELLULAR_4G.getNumber();
            case CELL_5G:
                return YizxRtb.ConnectionType.CT_CELLULAR_5G.getNumber();
            case WIFI:
                return YizxRtb.ConnectionType.CT_WIFI.getNumber();
            default:
                return YizxRtb.ConnectionType.CT_UNKNOWN.getNumber();
        }
    }
    public static int matchOperatortype(CarrierTypeEnum carrier) {
        switch (carrier) {
            case MOBILE:
                return YizxRtb.OperatorType.OT_MOBILE.getNumber();
            case TELECOM:
                return YizxRtb.OperatorType.OT_TELECOM.getNumber();
            case UNICOM:
                return YizxRtb.OperatorType.OT_UNICOM.getNumber();
            default:
                return YizxRtb.OperatorType.OT_UNKNOWN.getNumber();
        }
    }



}
