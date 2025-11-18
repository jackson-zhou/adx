package com.dezhong.adx.rtb.manager.tuia.enums;

import lombok.Getter;

/**
 * @author by wenfang.shen on 2022/10/12
 * see SlotTypeEnum
 */
@Getter
public enum TuiATypeEnum {
    /** 广告类型（0:横幅,1:开屏,3:插屏,4:视频贴片,5:原生,7:激励视频,8:文字链,9:浮标,10:全屏视频）目前可简单理解为纯图 1，信息流 5，视频 10*/
    /** 广告位类型： 1 – banner 2 – 开屏 3 – 插屏 4 – 原生 5 – 激励视频 */
    BANNER(0,"横幅"),
    SPLASHSCREEN(1,"开屏"),
    INTERSTITIAL(3,"插屏"),
    VIDEO_PATCH(4,"视频贴片"),
    NATIVE(5,"原生"),
    VIDEO_INCENTIVE(7,"激励视频"),
    TEXT_CHAIN(8,"文字链"),
    BUOY(9,"浮标"),
    VIDEO_FULL(10,"全屏视频");
    private final Integer index;
    private final String name;

    TuiATypeEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    public static Integer match(Integer type) {
        switch (type) {
            case 1:
                return TuiATypeEnum.BANNER.getIndex();
            case 2:
                return TuiATypeEnum.SPLASHSCREEN.getIndex();
            case 3:
                return TuiATypeEnum.INTERSTITIAL.getIndex();
            case 4:
                return TuiATypeEnum.NATIVE.getIndex();
            case 5:
                return TuiATypeEnum.VIDEO_INCENTIVE.getIndex();
            default:
                return null;
        }
    }

    public static Boolean isBanner(Integer tuiAType) {
        switch (tuiAType) {
            case 0:
            case 1:
            case 3:
                return true;
            default:
                return false;
        }
    }

    public static Boolean isNativead(Integer tuiAType) {
        switch (tuiAType) {
            case 5:
                return true;
            default:
                return false;
        }
    }

    public static Boolean isVideo(Integer tuiAType) {
        switch (tuiAType) {
            case 4:
                return true;
            case 7:
                return true;
            case 10:
                return true;
            default:
                return false;
        }
    }

}
