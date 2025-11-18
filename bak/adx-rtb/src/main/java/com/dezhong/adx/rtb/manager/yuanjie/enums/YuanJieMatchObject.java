package com.dezhong.adx.rtb.manager.yuanjie.enums;

import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;

/**
 * @author by Szl on 2022/01/24.
 */
public class YuanJieMatchObject {
    public static Integer slotType(Integer slotTypeId){
        switch (slotTypeId){
            case 1:
                return 3;
            case 2:
                return 1;
            case 3:
                return 4;
            case 4:
                return 2;
            default:
                return 5;
        }
    }

    public static Integer osType(OsTypeEnum osTypeEnum){
        switch (osTypeEnum){
            case ANDROID:
                return 1;
            case IOS:
                return 2;
            default:
                return 255;
        }
    }

    public static Integer carrierType(CarrierTypeEnum carrierTypeEnum){
        switch (carrierTypeEnum){
            case MOBILE:
                return 1;
            case UNICOM:
                return 2;
            case TELECOM:
                return 3;
            default:
                return 0;
        }
    }

    public static Integer connectionType(ConnectionTypeEnum connectionTypeEnum){
        switch (connectionTypeEnum){
            case CELL_UNKNOWN:
                return 1;
            case CELL_2G:
                return 2;
            case CELL_3G:
                return 3;
            case CELL_4G:
                return 4;
            case CELL_5G:
                return 5;
            case WIFI:
                return 100;
            case ETHERNET:
                return 101;
            default:
                return 0;
        }
    }
}
