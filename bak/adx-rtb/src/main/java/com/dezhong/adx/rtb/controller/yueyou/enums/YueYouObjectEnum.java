package com.dezhong.adx.rtb.controller.yueyou.enums;

import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.dezhong.adx.rtb.constant.enums.*;
import org.springframework.util.StringUtils;

/**
 * @author Szl
 * @date 2022/7/27 19:10
 */
public class YueYouObjectEnum {
    public static OrientationTypeEnum orientation(String orientation){
        switch (orientation){
            case "1":
                return OrientationTypeEnum.VERTICAL;
            case "2":
                return OrientationTypeEnum.HORIZONTAL;
            default:
                return OrientationTypeEnum.UNKNOWN;
        }
    }

    public static CarrierTypeEnum carrier(String carrier) {
        switch (carrier) {
            case "1":
                return CarrierTypeEnum.MOBILE;
            case "2":
                return CarrierTypeEnum.UNICOM;
            case "3":
                return CarrierTypeEnum.TELECOM;
            default:
                return CarrierTypeEnum.UNKNOWN;
        }
    }

    public static ConnectionTypeEnum connection(Integer connectionType){
        switch (connectionType){
            case 1:
                return ConnectionTypeEnum.ETHERNET;
            case 2:
                return ConnectionTypeEnum.WIFI;
            case 3:
                return ConnectionTypeEnum.CELL_UNKNOWN;
            case 4:
                return ConnectionTypeEnum.CELL_2G;
            case 5:
                return ConnectionTypeEnum.CELL_3G;
            case 6:
                return ConnectionTypeEnum.CELL_4G;
            case 7:
                return ConnectionTypeEnum.CELL_5G;
            default:
                return ConnectionTypeEnum.CONNECTION_UNKNOWN;
        }
    }

    public static DeviceTypeEnum deviceType(Integer deviceType){
        if (ObjectUtils.isEmpty(deviceType)){
            return DeviceTypeEnum.UNKNOWN;
        }
        switch (deviceType){
            case 0:
                return DeviceTypeEnum.PHONE;
            case 1:
                return DeviceTypeEnum.TABLET;
            case 2:
                return DeviceTypeEnum.COMPUTER;
            default:
            return DeviceTypeEnum.UNKNOWN;
        }
    }

    public static OsTypeEnum osType(String osType){
        switch (osType){
            case "android":
                return OsTypeEnum.ANDROID;
            case "ios":
                return OsTypeEnum.IOS;
            default:
                return OsTypeEnum.UNKNOWN;
        }
    }
}
