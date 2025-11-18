package com.dezhong.adx.rtb.manager.youdao.enums;

import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import lombok.Getter;

/**
 * @author by cjf on 2021/03/17.
 */
@Getter
public enum YouDaoDctReqEnum {
    UNKNOWN("其它",0),
    CELL_2G("移动⽹络2G Cellular Network – 2G", 11),
    CELL_3G("移动⽹络3G Cellular Network – 3G", 12),
    CELL_4G("移动⽹络4G Cellular Network – 4G", 13),
    CELL_5G("移动⽹络4G Cellular Network – 5G", 50),
    ;
    private final String desc;
    private final Integer id;

    YouDaoDctReqEnum(String desc, Integer id) {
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
                return UNKNOWN.getId();
        }
    }
}
