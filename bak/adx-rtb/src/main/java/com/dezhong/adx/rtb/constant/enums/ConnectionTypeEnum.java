package com.dezhong.adx.rtb.constant.enums;

import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;

public enum ConnectionTypeEnum {


    CONNECTION_UNKNOWN(0, "未知"),
    ETHERNET(1, "以太网"),
    WIFI(2, "WIFI"),
    CELL_UNKNOWN(3, "移动网络,未知代"),
    CELL_2G(4, "2G"),
    CELL_3G(5, "3G"),
    CELL_4G(6, "4G"),
    CELL_5G(7, "5G"),

    ;


    private final Integer index;
    private final String name;

    ConnectionTypeEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    @JSONField
    public Integer getIndex() {
        return index;
    }

    @JSONCreator
    public static ConnectionTypeEnum getCreativeOriginalType(Integer index) {
        for (ConnectionTypeEnum value : ConnectionTypeEnum.values()) {
            if (value.index.equals(index)) {
                return value;
            }
        }
        return CONNECTION_UNKNOWN;
    }

    public static boolean isValidDefault(ConnectionTypeEnum typeEnum) {
        if(ConnectionTypeEnum.CONNECTION_UNKNOWN.equals(typeEnum)){
            return false;
        }else{
            return true;
        }
    }

}








