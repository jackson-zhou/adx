package com.dezhong.adx.rtb.manager.sanliuling.enums;

import lombok.Getter;

/**
 * @author by cjf on 2021/03/17.
 */
@Getter
public enum SanliulingDeviceIdTypeEnum {
    UNKNOWN(0, "未知"),
    IMEI_MD5(1, "IMEI_MD5"),
    IDFA(2, "IDFA"),
    AAID(3, "AndroidID"),
    MAC(4, "Mac"),
    IDFV(5, "IDFV"),
    M2ID(6, "M2ID"),
    SERIALID(7, "SERIALID"),
    IMSI(8, "IMSI"),
    IMEI_SHA1(9, "IMEI_SHA1"),
    OAID(10, "OAID"),
    ;
    private final Integer id;
    private final String name;

    SanliulingDeviceIdTypeEnum(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public static Integer match(Integer hashType) {
        switch (hashType) {
            case 0:
                return UNKNOWN.getId();
            case 1:
                return IMEI_MD5.getId();
            case 2:
                return IDFA.getId();
            case 3:
                return AAID.getId();
            case 4:
                return MAC.getId();
            case 5:
                return IDFV.getId();
            case 6:
                return M2ID.getId();
            case 7:
                return SERIALID.getId();
            case 8:
                return IMSI.getId();
            case 9:
                return IMEI_SHA1.getId();
            case 10:
                return OAID.getId();
            default:
                return -1;
        }
    }
}
