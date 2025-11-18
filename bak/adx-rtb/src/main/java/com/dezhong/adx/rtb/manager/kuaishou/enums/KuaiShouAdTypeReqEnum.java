package com.dezhong.adx.rtb.manager.kuaishou.enums;

import lombok.Getter;

/**
 * @author by cjf on 2021/03/17.
 */
@Getter
public enum KuaiShouAdTypeReqEnum {

    SPLASH(4, "开屏⼴告位"),
    NATIVE(1, "原⽣⼴告位"),
    VIDEO(2, "激励视频"),
    ;
    private final Integer id;
    private final String name;

    KuaiShouAdTypeReqEnum(Integer id, String name) {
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
            case 2:
                return SPLASH.getId();
            case 4:
                return NATIVE.getId();
            case 5:
                return VIDEO.getId();
            default:
                return -1;
        }
    }
}
