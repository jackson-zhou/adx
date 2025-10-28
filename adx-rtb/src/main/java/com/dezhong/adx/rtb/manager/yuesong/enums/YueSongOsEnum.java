package com.dezhong.adx.rtb.manager.yuesong.enums;

import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import lombok.Getter;

@Getter
public enum YueSongOsEnum {
    ANDROID(0,"android1"),
    IOS(1,"ios")
    ;

    private final Integer index;
    private final String desc;

    YueSongOsEnum(Integer index, String desc) {
        this.index = index;
        this.desc = desc;
    }

    public static Integer match(OsTypeEnum osTypeEnum) {
        switch (osTypeEnum){
            case ANDROID:
            default:
                return YueSongOsEnum.ANDROID.getIndex();
            case IOS:
                return YueSongOsEnum.IOS.getIndex();

        }
    }
}
