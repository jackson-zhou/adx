package com.adx.rtb.domain.dsp.adapter.duomeng.enums;

import lombok.Getter;

/**
 * 多盟运营商类型枚举
 */
@Getter
public enum DuoMengCarrierTypeReqEnum {
    UNKNOWN(0, "其他"),
    CARRIER_CHINA_MOBILE(1, "移动"),
    CARRIER_CHINA_UNICOM(2, "联通"),
    CARRIER_CHINA_TELECOM(3, "电信");

    private final Integer key;
    private final String desc;

    DuoMengCarrierTypeReqEnum(Integer key, String desc) {
        this.key = key;
        this.desc = desc;
    }

    public static Integer match(String carrier) {
        if (carrier == null) {
            return UNKNOWN.getKey();
        }
        String carrierLower = carrier.toLowerCase();
        if (carrierLower.contains("mobile") || carrierLower.contains("移动")) {
            return CARRIER_CHINA_MOBILE.getKey();
        } else if (carrierLower.contains("unicom") || carrierLower.contains("联通")) {
            return CARRIER_CHINA_UNICOM.getKey();
        } else if (carrierLower.contains("telecom") || carrierLower.contains("电信")) {
            return CARRIER_CHINA_TELECOM.getKey();
        }
        return UNKNOWN.getKey();
    }
}

