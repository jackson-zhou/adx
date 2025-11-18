package com.dezhong.adx.rtb.manager.tianzao.enums;

import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import lombok.Getter;

import java.util.Arrays;
import java.util.Objects;

/**
 * 运营商:(不要传其他值，影响填充)CHINA_MOBILE=1;CHINA_TE LECOM=2;CHINA_UNICOM=3;
 * name see CarrierTypeEnum.class
 */
@Getter
public enum TianZaoOperatorTypeEnum {
   MOBILE(1, "CHINA_MOBILE"),
   LECOM(2,"LECOM"),
   UNICOM(3,"CHINA_UNICOM"),
    ;


    private final Integer index;
    private final String name;

    TianZaoOperatorTypeEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    public static Integer find(CarrierTypeEnum carrierType){
        if (Objects.isNull(carrierType)){
            return null;
        }
        TianZaoOperatorTypeEnum[] values = TianZaoOperatorTypeEnum.values();
        TianZaoOperatorTypeEnum tianZaoOperatorTypeEnum = Arrays.stream(values)
                .filter(operator -> carrierType.toString().equals(operator.toString())).findAny().orElse(null);
        if (Objects.nonNull(tianZaoOperatorTypeEnum)){
            return tianZaoOperatorTypeEnum.getIndex();
        }
        return null;
    }
}
