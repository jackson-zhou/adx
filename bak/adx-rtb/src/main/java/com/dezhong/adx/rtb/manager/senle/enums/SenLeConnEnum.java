package com.dezhong.adx.rtb.manager.senle.enums;

import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import lombok.Getter;

@Getter
public enum SenLeConnEnum {
    /*必填 网络连接类型0：5g 1：2g 2：3g 3：4g 4：wifi 5：other*/
    CONNECTION_UNKNOWN("5", "other"),
    WIFI("4", "WIFI"),
    CELL_2G("1", "2G"),
    CELL_3G("2", "3G"),
    CELL_4G("3", "4G"),
    CELL_5G("0", "5G"),

    ;


    private final String index;
    private final String name;

    SenLeConnEnum(String index, String name) {
        this.index = index;
        this.name = name;
    }

    public static String match(ConnectionTypeEnum connectionTypeEnum) {
        switch (connectionTypeEnum) {
            case WIFI:
                return SenLeConnEnum.WIFI.getIndex();
            case CELL_2G:
                return SenLeConnEnum.CELL_2G.getIndex();
            case CELL_3G:
                return SenLeConnEnum.CELL_3G.getIndex();
            case CELL_4G:
                return SenLeConnEnum.CELL_4G.getIndex();
            case CELL_5G:
                return SenLeConnEnum.CELL_5G.getIndex();
            default:
                return SenLeConnEnum.CONNECTION_UNKNOWN.getIndex();

        }
    }

}
