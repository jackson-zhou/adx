package com.dezhong.adx.rtb.manager.guangdiantong.enums;

import com.dezhong.adx.rtb.constant.enums.CarrierTypeEnum;
import lombok.Getter;

@Getter
public enum GuangDianTongCarrierTypeReqEnum {
    UNKNOWN("未知", 0),
    CARRIER_CHINA_MOBILE("中国移动", 1),
    CARRIER_CHINA_UNICOM("中国联通", 2),
    CARRIER_CHINA_TELECOM("中国电信", 3)
    ;
    private final String desc;
    private final Integer id;

    GuangDianTongCarrierTypeReqEnum(String desc, Integer id) {
        this.id = id;
        this.desc = desc;
    }

    public static Integer match(CarrierTypeEnum carrier) {
        switch (carrier) {
            case MOBILE:
                return CARRIER_CHINA_MOBILE.getId();
            case UNICOM:
                return CARRIER_CHINA_UNICOM.getId();
            case TELECOM:
                return CARRIER_CHINA_TELECOM.getId();
            default:
                return UNKNOWN.getId();

        }
    }
}
