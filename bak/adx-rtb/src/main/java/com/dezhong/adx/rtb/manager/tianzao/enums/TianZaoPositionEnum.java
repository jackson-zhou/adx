package com.dezhong.adx.rtb.manager.tianzao.enums;

import lombok.Getter;

/**
 * 广告类型，横幅=1(1);信息流=2(4);开屏广告=3(5);插屏=4(4);视频=5(5);激励视频=6(5)
 * 广告展现位置:顶部=1;底部=2;信息流内=3;中部=4;全屏=5
 */
@Getter
public enum TianZaoPositionEnum {
    TOP(1, "顶部"),
    BOTTOM(2, "底部"),
    INSIDE(3, "信息流内"),
    MIDDLE(4, "中部"),
    FULL_SCREEN(5, "全屏"),
    ;
    private final Integer index;
    private final String name;

    TianZaoPositionEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    public static Integer match(Integer adType) {
        switch (adType){
            case 1:
                return TOP.getIndex();
            case 2:
            case 4:
                return MIDDLE.getIndex();
            case 3:
            case 5:
                return FULL_SCREEN.getIndex();
            default:
                return null;
        }
    }

}
