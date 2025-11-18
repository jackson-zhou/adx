package com.dezhong.adx.rtb.manager.guangdiantong.enums;

import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2021/11/30 20:32
 */
@Getter
public enum GuangDianTongConnectionTypeReqEnum {
    CONNECTION_UNKNOWN("未知", 0),
    WIFI("wifi", 1),
    CELL_2G("2g", 2),
    CELL_3G("3g", 3),
    CELL_4G("4g", 4),
    CELL_5G("5g", 7),
    ETHERNET("以太网", 8),
    ;
    private final String desc;
    private final Integer id;

    GuangDianTongConnectionTypeReqEnum(String desc, Integer id) {
        this.desc = desc;
        this.id = id;
    }

    public static Integer match(ConnectionTypeEnum connectiontype) {
        switch (connectiontype) {
            case CELL_2G:
                return CELL_2G.getId();
            case CELL_3G:
                return CELL_3G.getId();
            case CELL_4G:
                return CELL_4G.getId();
            case CELL_5G:
                return CELL_5G.getId();
            case ETHERNET:
                return ETHERNET.getId();
            case WIFI:
                return WIFI.getId();
            default:
                return WIFI.getId();
        }
    }
}
