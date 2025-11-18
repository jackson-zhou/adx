package com.dezhong.adx.rtb.manager.youxuan.enums;

import com.dezhong.adx.rtb.constant.enums.OrientationTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2022/1/3 15:44
 */
@Getter
public enum YouXuanOrientationEnum {
    VERTICAL(2, "竖屏"),
    HORIZONTAL(1, "横屏"),
    ;

    /** 定义描述 */
    private final String desc;
    private final Integer id;

    //重写
    YouXuanOrientationEnum(Integer id , String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static Integer match(OrientationTypeEnum orientationType) {
        if (orientationType == OrientationTypeEnum.HORIZONTAL) {
            return HORIZONTAL.getId();
        }
        return VERTICAL.getId();
    }
}
