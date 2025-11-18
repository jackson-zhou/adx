package com.dezhong.adx.rtb.manager.xiguawuxiannew.neums;

import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import com.dezhong.adx.rtb.constant.enums.OrientationTypeEnum;
import com.dezhong.adx.rtb.manager.xiguawuxiannew.res.bean.XiGuaWuXianDataRes;
import lombok.Getter;

/**
 * @author zby  2023/2/1 15:55
 */
@Getter
public enum XiGuaWuXinNetWorkTypeEnum {
    UNKNOWN(ConnectionTypeEnum.CONNECTION_UNKNOWN, "unkown"),
    ETHERNET(ConnectionTypeEnum.ETHERNET, "ethernet"),
    WIFI(ConnectionTypeEnum.WIFI, "wifi"),
    CELL_2G(ConnectionTypeEnum.CELL_2G, "2G"),
    CELL_3G(ConnectionTypeEnum.CELL_3G, "3G"),
    CELL_4G(ConnectionTypeEnum.CELL_4G, "4G"),
    CELL_5G(ConnectionTypeEnum.CELL_5G, "5G"),
    ;

    private final ConnectionTypeEnum key;
    private final String v;

    XiGuaWuXinNetWorkTypeEnum(ConnectionTypeEnum key, String v) {
        this.key = key;
        this.v = v;
    }

    public static String match(ConnectionTypeEnum connectionTypeEnum) {
        for (XiGuaWuXinNetWorkTypeEnum value : XiGuaWuXinNetWorkTypeEnum.values()) {
            if (value.getKey().equals(connectionTypeEnum)) {
                return value.getV();
            }
        }
        return XiGuaWuXinNetWorkTypeEnum.UNKNOWN.getV();
    }
}
