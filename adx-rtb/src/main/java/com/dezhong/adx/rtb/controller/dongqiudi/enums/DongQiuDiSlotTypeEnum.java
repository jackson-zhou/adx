package com.dezhong.adx.rtb.controller.dongqiudi.enums;

import lombok.Getter;

/**
 * @author by cjf on 2021/05/28.
 */
@Getter
public enum DongQiuDiSlotTypeEnum {
    BANNER("横幅", "横幅固定⼴告位"),
    INTERSTITIAL("插屏", "插屏⼴告位"),
    SPLASH("开屏", "开屏⼴告位"),
    NATIVE("原⽣", "原⽣⼴告位"),
    VIDEO("激励", "激励视频"),
    ;
    private final String id;
    private final String name;

    DongQiuDiSlotTypeEnum(String id, String name) {
        this.id = id;
        this.name = name;
    }
}
