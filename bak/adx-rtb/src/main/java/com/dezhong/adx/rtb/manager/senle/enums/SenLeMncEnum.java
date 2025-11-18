package com.dezhong.adx.rtb.manager.senle.enums;

import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import lombok.Getter;

@Getter
public enum SenLeMncEnum {
    UNKNOWN("4", "其他"),
    MOBILE("1", "移动"),
    UNICOM("2", "联通"),
    TELECOM("3", "电信"),
    ;


    private final String index;
    private final String name;

    SenLeMncEnum(String index, String name) {
        this.index = index;
        this.name = name;
    }

    public static String match(CarrierTypeEnum carrierTypeEnum){
        switch (carrierTypeEnum){
            case UNICOM:
                return SenLeMncEnum.UNICOM.getIndex();
            case TELECOM:
                return SenLeMncEnum.TELECOM.getIndex();
            case UNKNOWN:
                return SenLeMncEnum.UNKNOWN.getIndex();
            case MOBILE:
            default:
                return SenLeMncEnum.MOBILE.getIndex();
        }
    }
}
