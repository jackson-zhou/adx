package com.dezhong.adx.rtb.manager.yuesong.enums;

import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import lombok.Getter;

/**
 * @author by wenfang.shen on 2022/10/19
 */
@Getter
public enum YueSongConnectTypeEnum {

    //网络类型1:2g 2:3g 3:wifi 4:unknown 5:4G
    CELL_2G(1, "2G"),
    CELL_3G(2, "3G"),
    WIFI(3, "WIFI"),
    CONNECTION_UNKNOWN(4, "未知"),
    CELL_4G(5, "4G"),

    ;


    private final Integer index;
    private final String name;

    YueSongConnectTypeEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    public static Integer match(ConnectionTypeEnum connectionType){
        switch (connectionType){
            case CELL_2G:
                return YueSongConnectTypeEnum.CELL_2G.getIndex();
            case CELL_3G:
                return YueSongConnectTypeEnum.CELL_3G.getIndex();
            case WIFI:
                return YueSongConnectTypeEnum.WIFI.getIndex();
            case CELL_4G:
            default:
                return YueSongConnectTypeEnum.CELL_4G.getIndex();
        }
    }


}
