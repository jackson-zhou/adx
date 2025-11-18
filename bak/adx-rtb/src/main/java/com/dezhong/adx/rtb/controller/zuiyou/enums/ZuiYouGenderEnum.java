package com.dezhong.adx.rtb.controller.zuiyou.enums;

import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import com.dezhong.adx.rtb.controller.zuiyou.protobuf.ZuiyouRtb;
import lombok.Getter;

/**
 * @author Szl
 * @date 2021/12/17 11:00
 */
@Getter
public enum ZuiYouGenderEnum {
    UNKNOWN(0 , "未知"),
    MALE(1 , "男性"),
    FEMALE(2 , "女性")
    ;

    /**
     * 性别编号
     */
    private final Integer genderId;
    /**
     * 性别
     */
    private final String gender;

    ZuiYouGenderEnum(Integer genderId , String gender){
        this.genderId = genderId;
        this.gender = gender;
    }

    public static String match(ZuiyouRtb.RtbRequest.User.Gender gender) {
        switch (gender) {
            case MALE:
                return MALE.getGender();
            case FEMALE:
                return FEMALE.getGender();
            default:
                return UNKNOWN.getGender();
        }
    }
}
