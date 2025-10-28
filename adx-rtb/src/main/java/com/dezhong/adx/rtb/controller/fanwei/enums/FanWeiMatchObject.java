package com.dezhong.adx.rtb.controller.fanwei.enums;

import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.util.ObjectUtil;
import org.springframework.util.StringUtils;

/**
 * @author by Szl on 2022/01/24.
 */
public class FanWeiMatchObject {
    public static OsTypeEnum matchOsType(Integer os) {
        if (ObjectUtil.isEmpty(os)) {
            return OsTypeEnum.UNKNOWN;
        }
        switch (os) {
            case 2:
                return OsTypeEnum.IOS;
            case 1:
                return OsTypeEnum.ANDROID;
            default:
                return OsTypeEnum.UNKNOWN;
        }
    }

    public static ConnectionTypeEnum matchConnectionType(Integer connectionType) {
        if (ObjectUtil.isEmpty(connectionType)) {
            return ConnectionTypeEnum.CONNECTION_UNKNOWN;
        }
        switch (connectionType) {
            case 1:
                return ConnectionTypeEnum.WIFI;
            case 2:
                return ConnectionTypeEnum.CELL_2G;
            case 3:
                return ConnectionTypeEnum.CELL_3G;
            case 4:
                return ConnectionTypeEnum.CELL_4G;
            case 5:
                return ConnectionTypeEnum.CELL_5G;
            case 6:
                return ConnectionTypeEnum.ETHERNET;
            case 7:
                return ConnectionTypeEnum.CELL_UNKNOWN;
            default:
                return ConnectionTypeEnum.CONNECTION_UNKNOWN;
        }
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
}
