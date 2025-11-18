package com.dezhong.adx.rtb.manager.duomeng.enums;

import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2021/11/30 20:32
 */
@Getter
public enum DuoMengConnectionTypeReqEnum {
    WIFI("wifi", 1),
    CELL_2G("2g", 2),
    CELL_3G("3g", 3),
    CELL_4G("4g", 4),
    CELL_5G("5g", 5),
    ;
    private final String desc;
    private final Integer id;

    DuoMengConnectionTypeReqEnum(String desc, Integer id) {
        this.desc = desc;
        this.id = id;
    }

    public static Integer match(ConnectionTypeEnum connectiontype) {
        switch (connectiontype) {
            case WIFI:
                return WIFI.getId();
            case CELL_2G:
                return CELL_2G.getId();
            case CELL_3G:
                return CELL_3G.getId();
            case CELL_4G:
                return CELL_4G.getId();
            case CELL_5G:
                return CELL_5G.getId();
            default:
                return 0;
        }
    }
}
