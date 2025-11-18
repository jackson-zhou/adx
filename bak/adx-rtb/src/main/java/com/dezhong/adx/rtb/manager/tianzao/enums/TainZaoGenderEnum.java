package com.dezhong.adx.rtb.manager.tianzao.enums;

import io.netty.util.internal.StringUtil;
import lombok.Getter;

@Getter
public enum TainZaoGenderEnum {
    UNKNOWN(0,"Unknown"),
    MALE(1,"Male"),
    FEMALE(2,"Female")
    ;
    //用户性别 Unknown=0 Male=1 Female=2;
    // 性别， M表示男性， F表示女性， O标识其他类型，不填充表示未知

    private final Integer genderId;
    private final String gender;

    TainZaoGenderEnum(Integer genderId, String gender) {
        this.genderId = genderId;
        this.gender = gender;
    }

    public static Integer match(String userGender) {
        if (StringUtil.isNullOrEmpty(userGender)){
            return null;
        }
        switch (userGender) {
            case "M":
                return MALE.getGenderId();
            case "F":
                return FEMALE.getGenderId();
            default:
                return null;
        }
    }
}
