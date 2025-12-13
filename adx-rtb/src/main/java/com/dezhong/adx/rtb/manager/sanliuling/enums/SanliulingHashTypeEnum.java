package com.dezhong.adx.rtb.manager.sanliuling.enums;

import lombok.Getter;

/**
 * @author by cjf on 2021/03/17.
 */
@Getter
public enum SanliulingHashTypeEnum {

    NONE(0, "未加密"),
    MD5(1, "MD5加密"),
    ;
    private final Integer id;
    private final String name;

    SanliulingHashTypeEnum(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public static Integer match(Integer hashType) {
        switch (hashType) {
            case 0:
                return NONE.getId();
            case 1:
                return MD5.getId();
            default:
                return -1;
        }
    }
}
