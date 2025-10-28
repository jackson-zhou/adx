package com.dezhong.adx.rtb.manager.paijin.enums;

import com.dezhong.adx.rtb.constant.enums.OrientationTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2022/1/3 15:44
 */
@Getter
public enum PaiJinOrientationEnum {
    VERTICAL(1, "竖屏"),
    HORIZONTAL(2, "横屏"),
    ;

    /** 定义描述 */
    private final String desc;
    private final Integer id;

    //重写
    PaiJinOrientationEnum(Integer id , String desc) {
        this.id = id;
        this.desc = desc;
    }

    public static Integer match(OrientationTypeEnum orientationType) {
        switch (orientationType){
            case HORIZONTAL:
                return HORIZONTAL.getId();
            case VERTICAL:
                return VERTICAL.getId();
            default:
                return 0;
        }
    }
}
