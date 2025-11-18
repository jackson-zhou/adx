package com.dezhong.adx.rtb.manager.ruidifuer.enums;

import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import lombok.Getter;

@Getter
public enum RuiDiFuErConnectionTypeEnum {
    //    网络类型
    //    0	无法探测网络状态;
    //    1	蜂窝数据接入;
    //    2：2G 网络;
    //    3： 3G 网络;
    //    4： 4G 网;
    //    5： 5G 网络;
    //    100：Wi-Fi 网络
    //    101：以太网接入;
    //    999：未知新类型	4
    CONNECTION_UNKNOWN(999, "未知新类型"),
    ETHERNET(101, "以太网"),
    WIFI(100, "Wi-Fi 网络"),
    CELL_UNKNOWN(1, "蜂窝数据接入"),
    CELL_2G(2, "2G"),
    CELL_3G(3, "3G"),
    CELL_4G(4, "4G"),
    CELL_5G(5, "5G"),

    ;


    private final Integer index;
    private final String name;

    RuiDiFuErConnectionTypeEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    public static Integer match(ConnectionTypeEnum connectionTypeEnum) {
        switch (connectionTypeEnum) {
            case CONNECTION_UNKNOWN:
                return RuiDiFuErConnectionTypeEnum.CONNECTION_UNKNOWN.getIndex();
            case ETHERNET:
                return RuiDiFuErConnectionTypeEnum.ETHERNET.getIndex();
            case WIFI:
                return RuiDiFuErConnectionTypeEnum.WIFI.getIndex();
            case CELL_UNKNOWN:
                return RuiDiFuErConnectionTypeEnum.CELL_UNKNOWN.getIndex();
            case CELL_2G:
                return RuiDiFuErConnectionTypeEnum.CELL_2G.getIndex();
            case CELL_3G:
                return RuiDiFuErConnectionTypeEnum.CELL_3G.getIndex();
            case CELL_5G:
                return RuiDiFuErConnectionTypeEnum.CELL_5G.getIndex();
            case CELL_4G:
            default:
                return RuiDiFuErConnectionTypeEnum.CELL_4G.getIndex();
        }
    }

}
