package com.dezhong.adx.rtb.controller.hupu.enums;

import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;
import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;

/**
 * @author by cjf on 2021/05/28.
 */
public enum HuPuConnectionTypeEnum {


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

    HuPuConnectionTypeEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    @JSONField
    public Integer getIndex() {
        return index;
    }

    @JSONCreator
    public static HuPuConnectionTypeEnum getCreativeOriginalType(Integer index) {
        for (HuPuConnectionTypeEnum value : HuPuConnectionTypeEnum.values()) {
            if (value.index.equals(index)) {
                return value;
            }
        }
        return CONNECTION_UNKNOWN;
    }

    public static ConnectionTypeEnum match(HuPuConnectionTypeEnum connectionType) {
        if(connectionType == null){
            return ConnectionTypeEnum.CONNECTION_UNKNOWN;
        }
        switch (connectionType) {
            case ETHERNET:
                return ConnectionTypeEnum.ETHERNET;
            case WIFI:
                return ConnectionTypeEnum.WIFI;
            case CELL_UNKNOWN:
                return ConnectionTypeEnum.CELL_UNKNOWN;
            case CELL_2G:
                return ConnectionTypeEnum.CELL_2G;
            case CELL_3G:
                return ConnectionTypeEnum.CELL_3G;
            case CELL_4G:
                return ConnectionTypeEnum.CELL_4G;
            case CELL_5G:
                return ConnectionTypeEnum.CELL_5G;
            default:
                return ConnectionTypeEnum.CONNECTION_UNKNOWN;
        }
    }

}
