package com.dezhong.adx.rtb.manager.ruidifuer.enums;

import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import lombok.Getter;

@Getter
public enum RuiDiFuErOsTypeEnum {
    ANDROID(1, "ANDROID"),
    IOS(2, "IOS"),
    ;


    private final Integer index;
    private final String name;

    RuiDiFuErOsTypeEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    public static Integer match(OsTypeEnum osTypeEnum) {
        switch (osTypeEnum) {
            case IOS:
                return RuiDiFuErOsTypeEnum.IOS.getIndex();
            case ANDROID:
            default:
                return RuiDiFuErOsTypeEnum.ANDROID.getIndex();
        }
    }


}
