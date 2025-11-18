package com.dezhong.adx.rtb.manager.tianzao.enums;

import com.dezhong.adx.rtb.constant.enums.ConnectionTypeEnum;
import lombok.Getter;

import java.util.Arrays;

@Getter
public enum TianZaoConnTypeEnum {
    CONNECTION_UNKNOWN(0,"Unknown"),
    WIFI(1,"Wifi"),
    CELL_2G(2,"2G"),
    CELL_3G(3,"3G"),
    CELL_4G(4,"4G"),
    CELL_5G(5,"5G"),
    ;


    private final Integer index;
    private final String name;

    TianZaoConnTypeEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    public static TianZaoConnTypeEnum[] values = TianZaoConnTypeEnum.values();

    public static int find(ConnectionTypeEnum connectionType){
        TianZaoConnTypeEnum tianZaoConnTypeEnum = Arrays.stream(values)
                .filter(connection -> connectionType.toString().equals(connection.toString())).findAny().orElse(null);
        return tianZaoConnTypeEnum.index;
    }
}