package com.dezhong.adx.rtb.manager.yunxi.enums;

import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import lombok.Getter;

@Getter
public enum YunXiConnectionTypeEnum {
    //0	未知
    //1	移动网络
    //2	WIFI
    CONNECTION_UNKNOWN(0, "未知"),
    WIFI(2, "WIFI"),
    CELL_UNKNOWN(1, "移动网络,未知代"),
    ;

    private final Integer index;
    private final String name;

    YunXiConnectionTypeEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    public static Integer match(ConnectionTypeEnum connectionType) {
        switch (connectionType) {
            case CELL_UNKNOWN:
            case CELL_2G:
            case CELL_3G:
            case CELL_4G:
            case CELL_5G:
            default:
                return YunXiConnectionTypeEnum.CELL_UNKNOWN.getIndex();
            case CONNECTION_UNKNOWN:
                return YunXiConnectionTypeEnum.CONNECTION_UNKNOWN.getIndex();
            case WIFI:
                return YunXiConnectionTypeEnum.WIFI.getIndex();
        }
    }
}
