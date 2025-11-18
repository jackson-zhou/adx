package com.dezhong.adx.rtb.manager.leyi.enums;

import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.manager.zuiyou.protobuf.ZuiYouRtb;

/**
 * @author by Szl on 2022/01/24.
 */
public class LeYiMatchObject {
    public static Integer matchSloType(Integer slotId){
        switch (slotId){
            case 1:
                return 0;
            case 2:
                return 2;
            case 3:
                return 1;
            case 4:
                return 3;
            case 5:
                return 4;
            default:
                return null;
        }
    }

    public static Integer matchDeviceType(DeviceTypeEnum devicetype) {
        switch (devicetype) {
            case PHONE:
                return 1;
            case TABLET:
                return 2;
            default:
                return 0;
        }

    }


    public static Integer matchOsType(OsTypeEnum osTypeEnum){
        switch (osTypeEnum){
            case ANDROID:
                return 2;
            case IOS:
                return 1;
            default:
                return 0;
        }
    }

    public static Integer matchConnectionType(ConnectionTypeEnum connectiontype) {
        switch (connectiontype) {
            case ETHERNET:
                return 1;
            case WIFI:
                return 2;
            case CELL_2G:
                return 3;
            case CELL_3G:
                return 4;
            case CELL_4G:
                return 5;
            case CELL_5G:
                return 6;
            default:
                return 0;
        }
    }

    public static Integer matchCarrierType(CarrierTypeEnum carrier) {
        switch (carrier) {
            case MOBILE:
                return 1;
            case TELECOM:
                return 2;
            case UNICOM:
                return 3;
            default:
                return 0;
        }
    }

}
