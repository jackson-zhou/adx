package com.dezhong.adx.rtb.manager.jugao.enums;

import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import lombok.Getter;

/**
 * @author by cjf on 2021/03/17.
 */
@Getter
public enum  JuGaoConnectionTypeReqEnum {
    UNKNOWN("未知", 5),
    WIFI("wifi", 4),
    CELL_2G("移动⽹络2G Cellular Network – 2G", 1),
    CELL_3G("移动⽹络3G Cellular Network – 3G", 2),
    CELL_4G("移动⽹络4G Cellular Network – 4G", 3),
    CELL_5G("移动⽹络4G Cellular Network – 5G", 0),
    ;
    private final String desc;
    private final Integer id;

    JuGaoConnectionTypeReqEnum(String desc, Integer id) {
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
                return UNKNOWN.getId();
        }
    }
}
