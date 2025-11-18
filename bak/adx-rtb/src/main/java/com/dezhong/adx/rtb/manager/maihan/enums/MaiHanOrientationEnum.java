package com.dezhong.adx.rtb.manager.maihan.enums;

import com.dezhong.adx.rtb.constant.enums.OrientationTypeEnum;
import lombok.Getter;

/**
 * @author by wenfang.shen on 2022/10/25
 */
@Getter
public enum MaiHanOrientationEnum {
    VERTICAL(0, "竖屏"),
    HORIZONTAL(90, "横屏"),
    ;

    private final Integer id;
    private final String desc;

    MaiHanOrientationEnum(Integer id, String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static Integer match(OrientationTypeEnum orientation) {
        switch (orientation) {
            case HORIZONTAL:
                return MaiHanOrientationEnum.HORIZONTAL.getId();
            case VERTICAL:
            default:
                return MaiHanOrientationEnum.VERTICAL.getId();
        }
    }

}
