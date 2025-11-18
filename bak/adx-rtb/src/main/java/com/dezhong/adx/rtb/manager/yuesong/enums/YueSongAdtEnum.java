package com.dezhong.adx.rtb.manager.yuesong.enums;

import lombok.Getter;

@Getter
public enum YueSongAdtEnum {
    //1:横幅 2：插屏 3：开屏 6: 视频 7：信息流
    BANNER(1, "横幅（BANNER）"),
    INTERSTITIAL(2, "插屏（INTERSTITIAL）"),
    SPLASHSCREEN(3, "开屏（SPLASHSCREEN）"),
    NATIVE(7, "原生（native）"),
    VIDEO(6, "视频（VIDEO）"),
    ;


    private final Integer index;
    private final String desc;

    YueSongAdtEnum(Integer index, String desc) {
        this.index = index;
        this.desc = desc;
    }

    public static Integer match(Integer slotTypeId) {
        switch (slotTypeId) {
            case 1:
                return YueSongAdtEnum.BANNER.getIndex();
            case 2:
                return YueSongAdtEnum.SPLASHSCREEN.getIndex();
            case 3:
                return YueSongAdtEnum.INTERSTITIAL.getIndex();
            case 4:
            default:
                return YueSongAdtEnum.NATIVE.getIndex();
            case 5:
                return YueSongAdtEnum.VIDEO.getIndex();
        }
    }

}
