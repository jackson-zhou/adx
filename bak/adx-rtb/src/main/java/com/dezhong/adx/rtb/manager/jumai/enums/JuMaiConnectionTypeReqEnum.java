package com.dezhong.adx.rtb.manager.jumai.enums;

import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2021/11/30 20:32
 */
@Getter
public enum JuMaiConnectionTypeReqEnum {
    WIFI("wifi", 0),
    CELL_2G("2G", 1),
    CELL_3G("3G", 2),
    CELL_4G("4G", 3),
    CELL_5G("5G", 4),
    ;
    private final String desc;
    private final Integer id;

    JuMaiConnectionTypeReqEnum(String desc, Integer id) {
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
            default:
                return WIFI.getId();
        }
    }
}
