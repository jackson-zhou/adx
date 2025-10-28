package com.dezhong.adx.rtb.manager.yuanjie.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;

import java.util.LinkedHashMap;
import java.util.Map;


public enum YuanJieMacroTypeEnum {

    DOWN_X("__DOWN_X__", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    DOWN_Y("__DOWN_Y__", MacroEnum.DOWN_Y, "用户手指按下时的纵坐标"),
    UP_X("__UP_X__", MacroEnum.UP_X, "用户手指离开手机屏幕时的横坐标"),
    UP_Y("__UP_Y__", MacroEnum.UP_Y, "用户手指离开手机屏幕时的纵坐标"),
    WIDTH("__WIDTH__", MacroEnum.WIDTH, "实际广告位的宽，单位为像素"),
    HEIGHT("__HEIGHT__", MacroEnum.HEIGHT, "实际广告位的高，单位为像素"),
    PNT_DOWN_X("__AD_DOWN_X__", MacroEnum.PNT_DOWN_X,"⽤户⼿指按下时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_DOWN_Y("__AD_DOWN_Y__",MacroEnum.PNT_DOWN_Y, "⽤户⼿指按下时 y 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_UP_X("__AD_UP_X__", MacroEnum.PNT_UP_X,"⽤户⼿指抬起时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_UP_Y("__AD_UP_Y__", MacroEnum.PNT_UP_Y,"⽤户⼿指抬起时 y 屏幕坐标 (以屏幕左上⾓作为原点的相对值)"),
    CLICKID("__CLICK_ID__", null, "需要把上报 URL 里的_CLICKID_转换成响应内容里的 clickid 值"),
    TS("__BC_TIME__", MacroEnum.TS, "事件触发时间(单位：毫秒)"),
    SEC("__BC_TIME_S__", MacroEnum.TS_S, "事件触发时间(单位：秒)");

    private final String key;
    private final String desc;
    private final MacroEnum contact;

    YuanJieMacroTypeEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (YuanJieMacroTypeEnum value : YuanJieMacroTypeEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }
}
