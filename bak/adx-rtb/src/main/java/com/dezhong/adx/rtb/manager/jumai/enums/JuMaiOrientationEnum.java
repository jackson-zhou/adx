package com.dezhong.adx.rtb.manager.jumai.enums;

import com.dezhong.adx.rtb.constant.enums.OrientationTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2022/1/3 15:44
 */
@Getter
public enum JuMaiOrientationEnum {
    UNKNOWN(0, "unknown"),
    VERTICAL(1, "landscape"),
    HORIZONTAL(2, "portrait"),
    ;

    /** 定义描述 */
    private final String desc;
    private final Integer id;

    //重写
    JuMaiOrientationEnum(Integer id , String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static Integer match(OrientationTypeEnum orientationType) {
        switch (orientationType) {
            case VERTICAL:
                return VERTICAL.getId();
            case HORIZONTAL:
                return HORIZONTAL.getId();
            default:
                return UNKNOWN.getId();
        }
    }
}
