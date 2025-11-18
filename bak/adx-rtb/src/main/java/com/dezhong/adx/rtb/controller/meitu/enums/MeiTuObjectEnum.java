package com.dezhong.adx.rtb.controller.meitu.enums;

import com.baomidou.mybatisplus.core.toolkit.ObjectUtils;
import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.controller.meitu.protobuf.MeiTuRtb;
import org.springframework.util.StringUtils;

/**
 * @author Szl
 * @date 2022/7/27 19:10
 */
public class MeiTuObjectEnum {
    public static ConnectionTypeEnum connectionType(MeiTuRtb.ConnectionType connection){
        if (ObjectUtils.isEmpty(connection)){
            return ConnectionTypeEnum.CONNECTION_UNKNOWN;
        }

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

    public static CarrierTypeEnum carrier(String carrier) {
        if (ObjectUtils.isEmpty(carrier)){
            return CarrierTypeEnum.UNKNOWN;
        }
        switch (carrier){
            case "46000":
                return CarrierTypeEnum.MOBILE;
            case "46002":
                return CarrierTypeEnum.TELECOM;
            case "46001":
                return CarrierTypeEnum.UNICOM;
            default:
                return CarrierTypeEnum.UNKNOWN;
        }
    }

    public static DeviceTypeEnum deviceType(Integer deviceType) {
        if (ObjectUtils.isEmpty(deviceType)) {
            return DeviceTypeEnum.UNKNOWN;
        }
        switch (deviceType) {
            case 0:
                return DeviceTypeEnum.PHONE;
            case 1:
                return DeviceTypeEnum.TABLET;
            case 2:
                return DeviceTypeEnum.COMPUTER;
            case 3:
                return DeviceTypeEnum.TELEVISION;
            default:
                return DeviceTypeEnum.UNKNOWN;
        }
    }

    public static OsTypeEnum osType(String osType) {
        if (!StringUtils.hasText(osType)) {
            return OsTypeEnum.UNKNOWN;
        }
        switch (osType) {
            case "android":
                return OsTypeEnum.ANDROID;
            case "iOS":
                return OsTypeEnum.IOS;
            default:
                return OsTypeEnum.UNKNOWN;
        }
    }
}
