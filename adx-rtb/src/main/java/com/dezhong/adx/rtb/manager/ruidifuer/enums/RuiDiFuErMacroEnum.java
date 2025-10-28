package com.dezhong.adx.rtb.manager.ruidifuer.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Getter
public enum RuiDiFuErMacroEnum {
    DOWN_X("_DOWN_X_",MacroEnum.DOWN_X,"相对于实际广告位左上角，用户手指按下时的横坐标"),
    DOWN_Y("_DOWN_Y_",MacroEnum.DOWN_Y,"相对于实际广告位左上角，用户手指按下时的纵坐标"),
    UP_X("_UP_X_",MacroEnum.UP_X,"相对于实际广告位左上角，用户手指离开手机屏幕时的横坐标"),
    UP_Y("_UP_Y_",MacroEnum.UP_Y,"相对于实际广告位左上角，用户手指离开手机屏幕时的纵坐标"),
    WIDTH("_WIDTH_",MacroEnum.WIDTH,"实际广告位的宽，单位为像素"),
    HEIGHT("_HEIGHT_",MacroEnum.HEIGHT,"实际广告位的高，单位为像素"),
    CLICKID("_CLICKID_",null,"需要把上报 URL 里的_CLICKID_转换成响应内容里的 clickid 值"),
    TS("_TS_",MacroEnum.TS,"事件触发时间(单位：毫秒)"),
    SEC("_SEC_",null,"事件触发时间(单位：秒)"),
    PNT_DOWN_X("_AB_DOWN_X_",MacroEnum.PNT_DOWN_X,"相对于手机屏幕左上角，用户手指按下时的横坐标"),
    PNT_DOWN_Y("_AB_DOWN_Y_",MacroEnum.PNT_DOWN_Y,"相对于手机屏幕左上角，用户手指按下时的纵坐标"),
    PNT_UP_X("_AB_UP_X_",MacroEnum.PNT_UP_X,"相对于手机屏幕左上角，用户手指离开时的横坐标"),
    PNT_UP_Y("_AB_UP_Y_",MacroEnum.PNT_UP_Y,"相对于手机屏幕左上角，用户手指离开时的纵坐标"),
    DP_WIDTH("_DP_WIDTH_",null,"实际广告位的宽，Android  端单位为逻辑像素（dp）"),
    DP_HEIGHT("_DP_HEIGHT_",null,"实际广告位的高，Android  端单位为逻辑像素（dp）"),
    DP_DOWN_X("_DP_DOWN_X_",null,"相对于实际广告位左上角，用户手指按下时的横坐标，Android 端单位为逻辑像素（dp）"),
    DP_DOWN_Y("_DP_DOWN_Y_",null,"相对于实际广告位左上角，用户手指按下时的纵坐标，Android 端单位为逻辑像素（dp）"),
    DP_UP_X("_DP_UP_X_",null,"相对于实际广告位左上角，用户手指离开时的横坐标，Android 端单位为逻辑像素（dp）"),
    DP_UP_Y("_DP_UP_Y_",null,"相对于实际广告位左上角，用户手指离开时的纵坐标，Android 端单位为逻辑像素（dp）")
    ;
    private final String key;
    private final String desc;
    private final MacroEnum contact;

    RuiDiFuErMacroEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (RuiDiFuErMacroEnum value : RuiDiFuErMacroEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }
}
