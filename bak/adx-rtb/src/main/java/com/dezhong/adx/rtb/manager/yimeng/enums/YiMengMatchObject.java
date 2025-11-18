package com.dezhong.adx.rtb.manager.yimeng.enums;

import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.manager.yimeng.protobuf.YiMengRtb;

import java.util.Collections;
import java.util.List;

/**
 * @author Szl Create on 2022/10/17 21:33
 */
public class YiMengMatchObject {
    /**
     * 调用 match 传参 全局  deviceTypeEnum
     * @return
     */
    public static YiMengRtb.DeviceType deviceTypeMatch(DeviceTypeEnum deviceTypeEnum) {
        //循环
        switch (deviceTypeEnum) {
            case COMPUTER:
                //如果是 TELEVISION 就返回 tv
                return YiMengRtb.DeviceType.PAD;
            case PHONE:
                return YiMengRtb.DeviceType.PHONE;
            default:
                //如果是 UNKNOWN 就返回 unknown
                return YiMengRtb.DeviceType.DEVICE_TYPE_UNKNOWN;
        }
    }

    public static YiMengRtb.OsType osTypeMatch(OsTypeEnum osTypeEnum) {
        switch (osTypeEnum) {
            case ANDROID:
                return YiMengRtb.OsType.ANDROID;
            case IOS:
                return YiMengRtb.OsType.IOS;
            default:
                return YiMengRtb.OsType.OS_TYPE_UNKNOWN;
        }
    }

    public static YiMengRtb.ConnType connectionTypeMatch(ConnectionTypeEnum connectionTypeEnum) {
        switch (connectionTypeEnum) {
            case WIFI:
                return YiMengRtb.ConnType.WIFI;
            case CELL_3G:
                return YiMengRtb.ConnType.CONN_3G;
            case CELL_4G:
                return YiMengRtb.ConnType.CONN_4G;
            case CELL_5G:
                return YiMengRtb.ConnType.CONN_5G;
            default:
                return YiMengRtb.ConnType.CONN_TYPE_UNKNOWN;
        }
    }

    public static YiMengRtb.Carrier carrierTypeMatch(CarrierTypeEnum carrierTypeEnum) {
        switch (carrierTypeEnum) {
            case MOBILE:
                return YiMengRtb.Carrier.MOBILE;
            case UNICOM:
                return YiMengRtb.Carrier.UNICOM;
            case TELECOM:
                return YiMengRtb.Carrier.TELECOM;
            default:
                return YiMengRtb.Carrier.CARRIER_UNKNOWN;
        }
    }

    public static Integer adType(Integer slotTypeId) {
        switch (slotTypeId) {
            case 1:
                return 3;
            case 2:
                return 1;
            case 3:
                return 5;
            case 4:
                return 2;
            default:
                return 4;

        }
    }

    public static List<Integer> specIdList(Integer slotTypeId) {
        switch (slotTypeId) {
            case 1:
                return Collections.singletonList(4);
            case 2:
                return Collections.singletonList(1);
            case 3:
                return Collections.singletonList(5);
            case 4:
                return Collections.singletonList(6);
            default:
                return Collections.singletonList(3);

        }
    }

    public static String tracking(Integer trackType){
        switch (trackType){
            case 11:
                return "CLOSE";
            case 12:
                return "CLICK";
            case 31:
                return "DOWN_START";
            case 32:
                return "DOWN_END";
            case 33:
                return "INSTALL_START";
            case 34:
                return "INSTALL_END";
            case 36:
                return "DP_SUCC";
            case 51:
                return "VIDEO_START";
            case 52:
                return "VIDEO_END";
            case 53:
                return "VIDEO_ONE_QUARTER";
            case 54:
                return "VIDEO_HALF";
            case 55:
                return "VIDEO_THREE_QUARTER";
            default:
                return "";
        }
    }
}
