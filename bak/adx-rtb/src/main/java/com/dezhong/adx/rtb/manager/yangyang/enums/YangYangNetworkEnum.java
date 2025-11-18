package com.dezhong.adx.rtb.manager.yangyang.enums;

import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import lombok.Getter;

/**
 * @author by wenfang.shen on 2022/10/18
 */
@Getter
public enum YangYangNetworkEnum {

    // 网络类型；0：未知；1：wifi；2：2G；3：3G；4：4G；5：5G
    CONNECTION_UNKNOWN(0, "未知"),
    WIFI(1, "wifi"),
    CELL_2G(2, "2G"),
    CELL_3G(3, "3G"),
    CELL_4G(4, "4G"),
    CELL_5G(5, "5G"),
    ;


    private final Integer index;
    private final String name;

    YangYangNetworkEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    public static Integer match(ConnectionTypeEnum connectionType) {
        switch (connectionType) {
            case WIFI:
                return YangYangNetworkEnum.WIFI.getIndex();
            case CELL_2G:
                return YangYangNetworkEnum.CELL_2G.getIndex();
            case CELL_3G:
                return YangYangNetworkEnum.CELL_3G.getIndex();
            case CELL_5G:
                return YangYangNetworkEnum.CELL_5G.getIndex();
            case CELL_4G:
            default:
                return YangYangNetworkEnum.CELL_4G.getIndex();
        }
    }
}
