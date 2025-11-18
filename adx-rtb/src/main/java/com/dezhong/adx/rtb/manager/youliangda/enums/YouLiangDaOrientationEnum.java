package com.dezhong.adx.rtb.manager.youliangda.enums;

import com.dezhong.adx.rtb.constant.enums.OrientationTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2022/1/3 15:44
 */
@Getter
public enum YouLiangDaOrientationEnum {
    VERTICAL(1, "竖屏"),
    HORIZONTAL(2, "横屏"),
    ;

    /** 定义描述 */
    private final String desc;
    private final Integer id;

    //重写
    YouLiangDaOrientationEnum(Integer id , String desc) {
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
