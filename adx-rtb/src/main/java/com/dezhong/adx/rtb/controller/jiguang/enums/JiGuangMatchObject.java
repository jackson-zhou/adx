package com.dezhong.adx.rtb.controller.jiguang.enums;

import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import org.springframework.util.StringUtils;

/**
 * @author by Szl on 2022/01/24.
 */
public class JiGuangMatchObject {
    public static OsTypeEnum matchOsType(String os) {
        if (!StringUtils.hasText(os)){
            return OsTypeEnum.UNKNOWN;
        }
        switch (os) {
            case "IOS":
                return OsTypeEnum.IOS;
            case "ANDROID":
                return OsTypeEnum.ANDROID;
            default:
                return OsTypeEnum.UNKNOWN;
        }
    }

    public static ConnectionTypeEnum matchConnectionType(String con){
        if (!StringUtils.hasText(con)){
            return ConnectionTypeEnum.CONNECTION_UNKNOWN;
        }
        switch (con){
            case "CELL_UNKNOWN":
                return ConnectionTypeEnum.CELL_UNKNOWN;
            case "CELL_2G":
                return ConnectionTypeEnum.CELL_2G;
            case "CELL_3G":
                return ConnectionTypeEnum.CELL_3G;
            case "CELL_4G":
                return ConnectionTypeEnum.CELL_4G;
            case "CELL_5G":
                return ConnectionTypeEnum.CELL_5G;
            case "WIFI":
                return ConnectionTypeEnum.WIFI;
            case "ETHERNET":
                return ConnectionTypeEnum.ETHERNET;
            default:
                return ConnectionTypeEnum.CONNECTION_UNKNOWN;
        }
    }
}
