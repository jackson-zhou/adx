package com.dezhong.adx.rtb.controller.zuiyou.enums;

import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.controller.zuiyou.protobuf.ZuiyouRtb;

/**
 * @author Szl
 * @date 2021/12/16 19:35
 */
public enum ZuiYouConnectionTypeEnum {
    ;

    public static ConnectionTypeEnum match(ZuiyouRtb.RtbRequest.Device.ConnectionType connectionType) {
        switch (connectionType) {
            case WIFI:
                return ConnectionTypeEnum.WIFI;
            case MOBILE_2G:
                return ConnectionTypeEnum.CELL_2G;
            case MOBILE_3G:
                return ConnectionTypeEnum.CELL_3G;
            case MOBILE_4G:
                return ConnectionTypeEnum.CELL_4G;
            case MOBILE_5G:
                return ConnectionTypeEnum.CELL_5G;
            default:
                return ConnectionTypeEnum.CONNECTION_UNKNOWN;
        }
    }
}
