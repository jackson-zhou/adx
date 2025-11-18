package com.adx.rtb.domain.dsp.adapter.duomeng.enums;

import lombok.Getter;

/**
 * 多盟连接类型枚举
 */
@Getter
public enum DuoMengConnectionTypeReqEnum {
    UNKNOWN(0, "unknown"),
    WIFI(1, "wifi"),
    CELL_2G(2, "2g"),
    CELL_3G(3, "3g"),
    CELL_4G(4, "4g"),
    CELL_5G(5, "5g");

    private final Integer id;
    private final String desc;

    DuoMengConnectionTypeReqEnum(Integer id, String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static Integer match(String connectionType) {
        if (connectionType == null) {
            return UNKNOWN.getId();
        }
        String ctLower = connectionType.toLowerCase();
        if (ctLower.contains("wifi")) {
            return WIFI.getId();
        } else if (ctLower.contains("2g")) {
            return CELL_2G.getId();
        } else if (ctLower.contains("3g")) {
            return CELL_3G.getId();
        } else if (ctLower.contains("4g")) {
            return CELL_4G.getId();
        } else if (ctLower.contains("5g")) {
            return CELL_5G.getId();
        }
        return UNKNOWN.getId();
    }
}

