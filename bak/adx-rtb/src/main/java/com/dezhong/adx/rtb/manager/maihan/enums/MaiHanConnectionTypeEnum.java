package com.dezhong.adx.rtb.manager.maihan.enums;

import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import lombok.Getter;

/**
 * @author by wenfang.shen on 2022/10/25
 */
@Getter
public enum MaiHanConnectionTypeEnum {
    //必填	联网方式 0：未知 1：wifi 2：2G 3：3G 4：4G 5：5G
    CONNECTION_UNKNOWN(0, "未知"),
    WIFI(1, "WIFI"),
    CELL_2G(2, "2G"),
    CELL_3G(3, "3G"),
    CELL_4G(4, "4G"),
    CELL_5G(5, "5G");


    private final Integer index;
    private final String name;

    MaiHanConnectionTypeEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    public static Integer match(ConnectionTypeEnum connectionTypeEnum) {
        switch (connectionTypeEnum) {
            case CONNECTION_UNKNOWN:
                return MaiHanConnectionTypeEnum.CONNECTION_UNKNOWN.getIndex();
            case WIFI:
                return MaiHanConnectionTypeEnum.WIFI.getIndex();
            case CELL_2G:
                return MaiHanConnectionTypeEnum.CELL_2G.getIndex();
            case CELL_3G:
                return MaiHanConnectionTypeEnum.CELL_3G.getIndex();
            case CELL_5G:
                return MaiHanConnectionTypeEnum.CELL_5G.getIndex();
            case CELL_4G:
            default:
                return MaiHanConnectionTypeEnum.CELL_4G.getIndex();
        }
    }

}
