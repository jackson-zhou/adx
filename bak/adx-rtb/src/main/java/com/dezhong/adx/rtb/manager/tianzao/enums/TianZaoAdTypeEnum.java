package com.dezhong.adx.rtb.manager.tianzao.enums;

import com.dezhong.adx.rtb.constant.enums.SlotTypeEnum;
import lombok.Getter;

import java.util.Arrays;
import java.util.Objects;

/**
 * name see
 */
@Getter
public enum TianZaoAdTypeEnum {
    // 广告类型，横幅=1;信息流=2;=3;插屏=4;视频=5;激励视频=6
    BANNER(1, "横幅"),
    NATIVE(2, "信息流"),
    SPLASHSCREEN(3, "开屏广告"),
    INTERSTITIAL(4, "插屏"),
    VIDEO(5, "视频");
    private final Integer index;
    private final String name;

    TianZaoAdTypeEnum(Integer index, String name) {
        this.index = index;
        this.name = name;
    }

    public static TianZaoAdTypeEnum[] values = TianZaoAdTypeEnum.values();

    public static Integer match(Integer slotTypeId) {
        SlotTypeEnum slotTypeEnum = SlotTypeEnum.getSlotTypeEnum(slotTypeId);
        if (Objects.isNull(slotTypeEnum)){
            return null;
        }
        TianZaoAdTypeEnum adTypeEnum = Arrays.stream(values)
                .filter(adType -> adType.toString().equals(slotTypeEnum.toString())).findAny().orElse(null);
        if (Objects.nonNull(adTypeEnum)){
            return adTypeEnum.getIndex();
        }
        return null;
    }

}
