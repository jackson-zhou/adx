package com.dezhong.adx.rtb.manager.maihan.enums;

import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import lombok.Getter;

/**
 * @author by wenfang.shen on 2022/10/25
 */
@Getter
public enum MaiHanCarrierEnum {
    UNKNOWN(0, "未知"),
    MOBILE(1, "移动"),
    UNICOM(2, "联通"),
    TELECOM(3, "电信"),
    ;


    private final Integer index;
    private final String name;

    MaiHanCarrierEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    public static Integer match(CarrierTypeEnum carrierTypeEnum) {
        switch (carrierTypeEnum) {
            case UNKNOWN:
                return MaiHanCarrierEnum.UNKNOWN.getIndex();
            case UNICOM:
                return MaiHanCarrierEnum.UNICOM.getIndex();
            case TELECOM:
                return MaiHanCarrierEnum.TELECOM.getIndex();
            case MOBILE:
            default:
                return MaiHanCarrierEnum.MOBILE.getIndex();
        }
    }

}
