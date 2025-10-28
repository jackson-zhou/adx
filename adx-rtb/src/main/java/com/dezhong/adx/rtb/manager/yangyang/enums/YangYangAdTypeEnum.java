package com.dezhong.adx.rtb.manager.yangyang.enums;

import lombok.Getter;

@Getter
public enum YangYangAdTypeEnum {
    //是	广告类型，1：开屏；2：Banner；3：信息流；4：插屏；5：普通视频；6：激励视频
    SPLASHSCREEN(1, "开屏（SPLASHSCREEN）"),
    BANNER(2, "横幅（BANNER）"),
    NATIVE(3, "原生（native）"),
    INTERSTITIAL(4, "插屏（INTERSTITIAL）"),
    VIDEO(5, "视频（VIDEO）"),
    INCENTIVE_VIDEO(6, "激励视频"),
    ;

    private final Integer index;
    private final String desc;

    YangYangAdTypeEnum(Integer index, String desc) {
        this.index = index;
        this.desc = desc;
    }

    public static Integer match(Integer slotTypeId) {
        switch (slotTypeId) {
            case 1:
                return YangYangAdTypeEnum.BANNER.getIndex();
            case 2:
                return YangYangAdTypeEnum.SPLASHSCREEN.getIndex();
            case 3:
                return YangYangAdTypeEnum.INTERSTITIAL.getIndex();
            case 5:
                return YangYangAdTypeEnum.VIDEO.getIndex();
            case 4:
            default:
                return YangYangAdTypeEnum.NATIVE.getIndex();
        }
    }
}
