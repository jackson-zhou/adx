package com.dezhong.adx.rtb.manager.tuia.enums;

import com.dezhong.adx.rtb.constant.enums.DeviceTypeEnum;
import lombok.Getter;

/**
 * @author by wenfang.shen on 2022/10/12
 */
@Getter
public enum TuiADevicetypeEnum {
    UNKNOWN(0,"未知"),

    PHONE(2,"移动手机"),

    TABLET(3,"平板电脑"),

    TELEVISION(6,"互联网电视");

    private final Integer index;
    private final String name;

    TuiADevicetypeEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    public static Integer match(DeviceTypeEnum deviceType) {
        switch (deviceType) {
            case PHONE:
                return TuiADevicetypeEnum.PHONE.getIndex();
            case TABLET:
                return TuiADevicetypeEnum.TABLET.getIndex();
            case TELEVISION:
                return TuiADevicetypeEnum.TELEVISION.getIndex();
            case UNKNOWN:
            default:
                return TuiADevicetypeEnum.UNKNOWN.getIndex();
        }
    }
}
