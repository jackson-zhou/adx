package com.dezhong.adx.rtb.manager.yunxi.enums;

import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import lombok.Getter;

/**
 * @author by wenfang.shen on 2022/10/28
 */
@Getter
public enum YunXiMncEnum {
    UNKNOWN(0, "未知"),
    MOBILE(1, "中国移动"),
    UNICOM(3, "中国联通"),
    TELECOM(2, "中国电信");

    private final Integer index;
    private final String name;

    YunXiMncEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    public static Integer match(CarrierTypeEnum carrierType) {
        switch (carrierType) {
            case UNKNOWN:
                return YunXiMncEnum.UNKNOWN.getIndex();
            case UNICOM:
                return YunXiMncEnum.UNICOM.getIndex();
            case TELECOM:
                return YunXiMncEnum.TELECOM.getIndex();
            case MOBILE:
            default:
                return YunXiMncEnum.MOBILE.getIndex();
        }
    }
}
