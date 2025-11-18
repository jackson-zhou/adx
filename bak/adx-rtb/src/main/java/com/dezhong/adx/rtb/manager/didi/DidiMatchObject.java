package com.dezhong.adx.rtb.manager.didi;

import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.manager.didi.protobuf.DidiRtb;
import org.springframework.util.StringUtils;

/**
 * @author by cjf on 2021/08/10.
 */
public class DidiMatchObject {

    public static DidiRtb.DeviceType matchDeviceType(DeviceTypeEnum deviceTypeEnum) {
        switch (deviceTypeEnum) {
            case PHONE:
                return DidiRtb.DeviceType.device_type_phone;
            case TABLET:
                return DidiRtb.DeviceType.device_type_tablet;
            default:
                return DidiRtb.DeviceType.device_type_unknown;
        }
    }

    public static DidiRtb.Os matchOs(OsTypeEnum os) {
        switch (os) {
            case IOS:
                return DidiRtb.Os.os_ios;
            case ANDROID:
                return DidiRtb.Os.os_android;
            default:
                return DidiRtb.Os.os_unknown;
        }
    }

    public static DidiRtb.ConnectionType matchConnectionType(ConnectionTypeEnum connectiontype) {
        switch (connectiontype) {
            case CELL_2G:
                return DidiRtb.ConnectionType.connection_type_2g;
            case CELL_3G:
                return DidiRtb.ConnectionType.connection_type_3g;
            case CELL_4G:
                return DidiRtb.ConnectionType.connection_type_4g;
            case CELL_5G:
                return DidiRtb.ConnectionType.connection_type_5g;
            case WIFI:
                return DidiRtb.ConnectionType.connection_type_wifi;
            default:
                return DidiRtb.ConnectionType.connection_type_unknown;
        }
    }

    public static DidiRtb.Carrier matchCarrier(CarrierTypeEnum carrier) {
        if (carrier == null) {
            return DidiRtb.Carrier.carrier_unknown;
        }
        switch (carrier) {
            case MOBILE:
                return DidiRtb.Carrier.carrier_china_mobile;
            case TELECOM:
                return DidiRtb.Carrier.carrier_china_telecom;
            case UNICOM:
                return DidiRtb.Carrier.carrier_china_unicom;
            default:
                return DidiRtb.Carrier.carrier_unknown;
        }

    }

    public static DidiRtb.Brand matchMake(String make) {
        if (!StringUtils.hasText(make)) {
            return DidiRtb.Brand.brand_unknown;
        }
        String upMake = make.toUpperCase();
        if (upMake.contains("HUAWEI")) {
            return DidiRtb.Brand.brand_huawei;
        } else if (upMake.contains("HONOR")) {
            return DidiRtb.Brand.brand_honor;
        } else if (upMake.contains("XIAOMI")) {
            return DidiRtb.Brand.brand_mi;
        } else if (upMake.contains("REDMI")) {
            return DidiRtb.Brand.brand_redmi;
        } else if (upMake.contains("OPPO")) {
            return DidiRtb.Brand.brand_oppo;
        } else if (upMake.contains("VIVO")) {
            return DidiRtb.Brand.brand_vivo;
        } else if (upMake.contains("APPLE")) {
            return DidiRtb.Brand.brand_apple;
        } else if (upMake.contains("SAMSUNG")) {
            return DidiRtb.Brand.brand_samsung;
        } else if (upMake.contains("MEIZU")) {
            return DidiRtb.Brand.brand_meizu;
        } else if (upMake.contains("SMARTISAN")) {
            return DidiRtb.Brand.brand_smartisan;
        } else if (upMake.contains("ZTE")) {
            return DidiRtb.Brand.brand_zte;
        } else if (upMake.contains("NUBIA")) {
            return DidiRtb.Brand.brand_nubia;
        } else if (upMake.contains("HTC")) {
            return DidiRtb.Brand.brand_htc;
        } else if (upMake.contains("SONY")) {
            return DidiRtb.Brand.brand_sony;
        } else if (upMake.contains("LG")) {
            return DidiRtb.Brand.brand_lg;
        } else if (upMake.contains("LENOVO")) {
            return DidiRtb.Brand.brand_lenovo;
        } else if (upMake.contains("MOTOROLA")) {
            return DidiRtb.Brand.brand_motorola;
        } else if (upMake.contains("NOKIA")) {
            return DidiRtb.Brand.brand_nokia;
        } else if (upMake.contains("ASUS")) {
            return DidiRtb.Brand.brand_asus;
        } else if (upMake.contains("PHILIPS")) {
            return DidiRtb.Brand.brand_philips;
        } else if (upMake.contains("ONEPLUS")) {
            return DidiRtb.Brand.brand_oneplus;
        } else if (upMake.contains("REALME")) {
            return DidiRtb.Brand.brand_realme;
        } else if (upMake.contains("BLACKSHARK")) {
            return DidiRtb.Brand.brand_blackshark;
        } else if (upMake.contains("ROG")) {
            return DidiRtb.Brand.brand_rog;
        } else if (upMake.contains("IQOO")) {
            return DidiRtb.Brand.brand_iqoo;
        } else if (upMake.contains("KTOUCH")) {
            return DidiRtb.Brand.brand_ktouch;
        } else if (upMake.contains("DOOV")) {
            return DidiRtb.Brand.brand_doov;
        } else if (upMake.contains("XIAOLAJIAO")) {
            return DidiRtb.Brand.brand_xiaolajiao;
        }
        return DidiRtb.Brand.brand_unknown;
    }
}
