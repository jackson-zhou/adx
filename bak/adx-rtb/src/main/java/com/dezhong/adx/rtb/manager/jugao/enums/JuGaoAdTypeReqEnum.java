package com.dezhong.adx.rtb.manager.jugao.enums;

import lombok.Getter;

/**
 * @author by cjf on 2021/03/17.
 */
@Getter
public enum JuGaoAdTypeReqEnum {

    BANNER(1, "横幅固定⼴告位"),
    INTERSTITIAL(4, "插屏⼴告位"),
    SPLASH(2, "开屏⼴告位"),
    NATIVE(3, "原⽣⼴告位"),
    VIDEO(5, "激励视频"),
    ;
    private final Integer id;
    private final String name;

    JuGaoAdTypeReqEnum(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * impType =
     * 1	横幅（banner）
     * 2	开屏（splashscreen）
     * 3	插屏（interstitial）
     * 4	原生（native）
     * 5	视频（video）
     *
     * @param impType 我们自己的广告类型
     * @return SlotType
     */
    public static Integer match(Integer impType) {
        switch (impType) {
            case 1:
                return BANNER.getId();
            case 2:
                return SPLASH.getId();
            case 3:
                return INTERSTITIAL.getId();
            case 4:
                return NATIVE.getId();
            case 5:
                return VIDEO.getId();
            default:
                return -1;
        }
    }
}
