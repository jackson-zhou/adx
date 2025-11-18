package com.dezhong.adx.rtb.manager.yangyang.enums;

import com.dezhong.adx.rtb.constant.enums.OsTypeEnum;
import lombok.Getter;

@Getter
public enum YangYangOsEnum {

    // 1：IOS；2：Android；3：Windows Phone；4：PC；5：其他
    IOS(1,"IOS"),
    ANDROID(2,"ANDROID"),
    WINDOWS_PHONE(3,"WINDOWS PHONE"),
    PC(4,"PC"),
    UNKNOWN(5,"其他"),
    ;
    private final Integer index;
    private final String desc;

    YangYangOsEnum(Integer index, String desc) {
        this.index = index;
        this.desc = desc;
    }

    public static Integer match(OsTypeEnum osTypeEnum) {
        switch (osTypeEnum) {
            case UNKNOWN:
                return YangYangOsEnum.UNKNOWN.getIndex();
            case IOS:
                return YangYangOsEnum.IOS.getIndex();
            case ANDROID:
            default:
                return YangYangOsEnum.ANDROID.getIndex();
        }
    }
}
