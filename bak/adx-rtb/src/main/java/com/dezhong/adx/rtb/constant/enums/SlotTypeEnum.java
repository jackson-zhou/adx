package com.dezhong.adx.rtb.constant.enums;

import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;

/**
 * @author by cjf on 2021/04/25.
 */
public enum SlotTypeEnum {
    UNKNOWN(0, "UNKNOWN"),
    BANNER(1, "横幅"),
    SPLASHSCREEN(2, "开屏"),
    INTERSTITIAL(3, "插屏"),
    NATIVE(4, "原生"),
    VIDEO(5, "激励视频"),

    ;


    private final Integer index;
    private final String desc;

    SlotTypeEnum(Integer index, String desc) {
        this.index = index;
        this.desc = desc;
    }

    @JSONField
    public Integer getIndex() {
        return index;
    }

    @JSONCreator
    public static SlotTypeEnum getSlotTypeEnum(Integer index) {
        for (SlotTypeEnum value : SlotTypeEnum.values()) {
            if (value.index.equals(index)) {
                return value;
            }
        }
        return UNKNOWN;
    }
}
