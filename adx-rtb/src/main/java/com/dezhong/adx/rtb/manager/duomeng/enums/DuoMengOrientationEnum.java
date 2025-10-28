package com.dezhong.adx.rtb.manager.duomeng.enums;

import com.dezhong.adx.rtb.constant.enums.OrientationTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2022/1/3 15:44
 */
@Getter
public enum DuoMengOrientationEnum {
    UNKNOWN(0, "未知"),
    VERTICAL(1, "竖屏"),
    HORIZONTAL(2, "横屏"),
    ;

    /** 定义描述 */
    private final String desc;
    private final Integer id;

    //重写
    DuoMengOrientationEnum(Integer id , String desc) {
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
