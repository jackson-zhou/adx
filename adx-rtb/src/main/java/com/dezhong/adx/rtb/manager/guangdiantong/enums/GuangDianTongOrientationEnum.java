package com.dezhong.adx.rtb.manager.guangdiantong.enums;

import com.dezhong.adx.rtb.constant.enums.OrientationTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2022/1/3 15:44
 */
@Getter
public enum GuangDianTongOrientationEnum {
    VERTICAL(0, "landscape"),
    HORIZONTAL(90, "portrait"),
    ;

    /** 定义描述 */
    private final String desc;
    private final Integer id;

    //重写
    GuangDianTongOrientationEnum(Integer id , String desc) {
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
