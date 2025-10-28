package com.dezhong.adx.rtb.manager.woke.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author by wenfang.shen on 2022/10/31
 */
@Getter
public enum WokeMacroEnum {
    DOWN_X("IT_CLK_PNT_DOWN_X", MacroEnum.DOWN_X, "用户手指按下时的横坐标（相对于广告位左上角）"),
    DOWN_Y("IT_CLK_PNT_DOWN_Y", MacroEnum.DOWN_Y, "用户手指按下时的纵坐标（相对于广告位左上角）"),
    UP_X("IT_CLK_PNT_UP_X", MacroEnum.UP_X, "用户手指离开屏幕时的横坐标（相对于广告位左上角）"),
    UP_Y("IT_CLK_PNT_UP_Y", MacroEnum.UP_Y, "用户手指离开屏幕时的纵坐标（相对于广告位左上角）"),
    WIDTH("IT_R_AD_WIDTH", MacroEnum.WIDTH, "实际广告位宽度，单位像素"),
    HEIGHT("IT_R_AD_HEIGHT", MacroEnum.HEIGHT, "实际广告位高度，单位像素"),
    RC_TIMESTAMP("IT_RC_TIMESTAMP", null, "点击时的UTC 时间戳"),
    PNT_DOWN_X("IT_SCN_CLK_DOWN_X", MacroEnum.PNT_DOWN_X, "用户手指按下时的横坐标（相对于屏幕左上角）"),
    PNT_DOWN_Y("IT_SCN_CLK_DOWN_Y", MacroEnum.PNT_DOWN_Y, "用户手指按下时的纵坐标（相对于屏幕左上角）"),
    PNT_UP_X("IT_SCN_CLK_UP_X", MacroEnum.PNT_UP_X, "用户手指离开屏幕时的横坐标（相对于屏幕左上角）"),
    PNT_UP_Y("IT_SCN_CLK_UP_Y", MacroEnum.PNT_UP_Y, "用户手指离开屏幕时的纵坐标（相对于屏幕左上角）"),
    TS_S("IT_N_TIMESTAMP_S", MacroEnum.TS_S, "当前时间戳秒数"),
    TS("IT_N_TIMESTAMP", MacroEnum.TS, "当前时间戳毫秒(13 位)");
    private final String key;
    private final String desc;
    private final MacroEnum contact;

    WokeMacroEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (WokeMacroEnum value : WokeMacroEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }
}
