package com.dezhong.adx.rtb.manager.youxuan.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author Szl
 * @date 2021/11/26 15:50
 */
@Getter
public enum YouXuanMacroTypeEnum {
    DOWN_X("__DOWN_MX__", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    DOWN_Y("__DOWN_MY__ ", MacroEnum.DOWN_Y, "用户手指按下时的纵坐标"),
    UP_X("__UP_MX__", MacroEnum.UP_X, "用户手指离开手机屏幕时的横坐标"),
    UP_Y("__UP_MY__", MacroEnum.UP_Y, "用户手指离开手机屏幕时的纵坐标"),
    WIDTH("__PWIDTH__", MacroEnum.WIDTH,"实际⼴告位的宽，单位为像素"),
    HEIGHT("__PHEIGHT__",MacroEnum.HEIGHT, "实际⼴告位的高，单位为像素"),
    PNT_DOWN_X("__DOWN_PX__",MacroEnum.PNT_DOWN_X, "⽤户⼿指按下时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_DOWN_Y("__DOWN_PY__",MacroEnum.PNT_DOWN_Y, "⽤户⼿指按下时 y 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_UP_X("__UP_PX__",MacroEnum.PNT_UP_X, "⽤户⼿指抬起时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_UP_Y("__UP_PY__",MacroEnum.PNT_UP_Y, "⽤户⼿指抬起时 y 屏幕坐标 (以屏幕左上⾓作为原点的相对值)"),
    TS_S("__EVENT_TIME__", MacroEnum.TS_S, "事件触发时间(单位：秒)"),
    TS("__TS__",MacroEnum.TS, "当前的时间戳,,单位毫秒（Unix时间戳13位）"),
    AD_LT_X("__AD_LT_X__", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    AD_LT_Y("__AD_LT_Y__ ", MacroEnum.DOWN_Y, "用户手指按下时的纵坐标"),
    AD_RB_X("__AD_RB_X__", MacroEnum.UP_X, "用户手指离开手机屏幕时的横坐标"),
    AD_RB_Y("__AD_RB_Y__", MacroEnum.UP_Y, "用户手指离开手机屏幕时的纵坐标"),


    ;

    private final String key;
    private final String desc;
    private final MacroEnum contact;

    YouXuanMacroTypeEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String,MacroEnum> mappingResult(){
        Map<String,MacroEnum> data = new LinkedHashMap<>();
        for (YouXuanMacroTypeEnum value : YouXuanMacroTypeEnum.values()) {
            data.put(value.key,value.contact);
        }
        return data;
    }
}
