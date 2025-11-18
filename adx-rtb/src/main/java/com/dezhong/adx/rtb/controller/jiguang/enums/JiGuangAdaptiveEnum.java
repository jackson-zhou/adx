package com.dezhong.adx.rtb.controller.jiguang.enums;

import com.dezhong.adx.rtb.constant.enums.SlotTypeEnum;
import lombok.Getter;

/**
 * @author Szl
 * @date 2021/12/17 11:28
 */
@Getter
public enum JiGuangAdaptiveEnum {
    OPEN_SCREEN("ad_slot_id", "APUS_开屏", SlotTypeEnum.SPLASHSCREEN, 9182510),
    NATIVE("ad_slot_id", "APUS_原生", SlotTypeEnum.SPLASHSCREEN, 1),
    ;


    //极光广告唯一标识
    private final String uniquelyId;
    //广告名称
    private final String slotName;
    //广告类型
    private final SlotTypeEnum slotType;
    //adx 广告编号
    private final Integer tagid;

    JiGuangAdaptiveEnum(String uniquelyId, String slotName, SlotTypeEnum slotType, Integer tagid) {
        this.slotName = slotName;
        this.slotType = slotType;
        this.uniquelyId = uniquelyId;
        this.tagid = tagid;
    }

    public static JiGuangAdaptiveEnum getTagid(String uniquelyId) {
        for (JiGuangAdaptiveEnum value : JiGuangAdaptiveEnum.values()) {
            if (value.uniquelyId.equals(uniquelyId)) {
                return value;
            }
        }
        return null;
    }
}
