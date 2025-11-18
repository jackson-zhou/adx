package com.dezhong.adx.rtb.manager.senle.enums;

import lombok.Getter;

/**
 * @author by wenfang.shen on 2022/10/17
 * 广告类型 1：横幅广告；2：开屏广告；3：原生信息流广告；4：插屏广告；5：激励视频；6: 原生视频
 */
@Getter
public enum SenLeTypeEnum {

    BANNER("1", "横幅（BANNER）"),
    SPLASHSCREEN("2", "开屏（SPLASHSCREEN）"),
    NATIVE("3", "原生信息流广告"),
    INTERSTITIAL("4", "插屏（INTERSTITIAL）"),
    INCENTIVE_VIDEO("5", "激励视频"),
    VIDEO("6", "视频（VIDEO）");


    private final String index;
    private final String desc;

    SenLeTypeEnum(String index, String desc) {
        this.index = index;
        this.desc = desc;
    }

    /**
     *
     * @param type see SlotTypeEnum
     * @return
     */
    public static String match(Integer type) {
        switch (type) {
            case 1:
                return SenLeTypeEnum.BANNER.getIndex();
            case 2:
                return SenLeTypeEnum.SPLASHSCREEN.getIndex();
            case 3:
                return SenLeTypeEnum.INTERSTITIAL.getIndex();
            case 5:
                return SenLeTypeEnum.VIDEO.getIndex();
            case 4:
            default:
                return SenLeTypeEnum.NATIVE.getIndex();

        }
    }

}
