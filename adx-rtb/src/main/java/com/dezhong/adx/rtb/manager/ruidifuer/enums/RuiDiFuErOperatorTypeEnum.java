package com.dezhong.adx.rtb.manager.ruidifuer.enums;

import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import lombok.Getter;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Getter
public enum RuiDiFuErOperatorTypeEnum {
    /*	必填	运营商类型 0：未知运营商; 1: 中国移动; 2: 中国电信; 3: 中国联通; 99: 其他运营商;	1*/
    UNKNOWN(0, "未知"),
    MOBILE(1, "移动"),
    UNICOM(3, "联通"),
    TELECOM(2, "电信"),
    OTHER(99, "电信"),

    ;


    private final Integer index;
    private final String name;

    RuiDiFuErOperatorTypeEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    public static Integer match(CarrierTypeEnum carrierTypeEnum) {
        switch (carrierTypeEnum) {
            case UNKNOWN:
                return RuiDiFuErOperatorTypeEnum.UNKNOWN.getIndex();
            case UNICOM:
                return RuiDiFuErOperatorTypeEnum.UNICOM.getIndex();
            case TELECOM:
                return RuiDiFuErOperatorTypeEnum.TELECOM.getIndex();
            case MOBILE:
            default:
                return RuiDiFuErOperatorTypeEnum.MOBILE.getIndex();
        }
    }
}
