package com.dezhong.adx.rtb.manager.paijin.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author Szl
 * @date 2021/11/26 15:50
 */
@Getter
public enum PaiJinMacroTypeEnum {
    DOWN_X("__DOWN_X__", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    DPDOWN_X("__DP_DOWN_X__", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    DOWN_Y("__DOWN_Y__", MacroEnum.DOWN_Y, "用户手指按下时的纵坐标"),
    DPDOWN_Y("__DP_DOWN_Y__", MacroEnum.DOWN_Y, "用户手指按下时的纵坐标"),
    C_DOWN_X("__C_DOWN_X__", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    C_DOWN_Y("__C_DOWN_Y__", MacroEnum.DOWN_Y, "用户手指按下时的纵坐标"),

    UP_X("__UP_X__", MacroEnum.UP_X, "用户手指离开手机屏幕时的横坐标"),
    DPUP_X("__DP_UP_X__", MacroEnum.UP_X, "用户手指离开手机屏幕时的横坐标"),
    UP_Y("__UP_Y__", MacroEnum.UP_Y, "用户手指离开手机屏幕时的纵坐标"),
    DPUP_Y("__DP_UP_Y__", MacroEnum.UP_Y, "用户手指离开手机屏幕时的纵坐标"),

    WIDTH("__WIDTH__", MacroEnum.WIDTH,"实际⼴告位的宽，单位为像素"),
    DPWIDTH("__DP_WIDTH__", MacroEnum.WIDTH,"实际⼴告位的宽，单位为像素"),
    HEIGHT("__HEIGHT__",MacroEnum.HEIGHT, "实际⼴告位的高，单位为像素"),
    DPHEIGHT("__DP_HEIGHT__",MacroEnum.HEIGHT, "实际⼴告位的高，单位为像素"),
    REQWIDTH("__REQ_WIDTH__", MacroEnum.WIDTH,"实际⼴告位的宽，单位为像素"),
    REQHEIGHT("__REQ_HEIGHT__",MacroEnum.HEIGHT, "实际⼴告位的高，单位为像素"),

    TS_S("__TS__", MacroEnum.TS_S, "事件触发时间(单位：秒)"),
    TS("__MTS__",MacroEnum.TS, "当前的时间戳,,单位毫秒（Unix时间戳13位）"),
    ;

    private final String key;
    private final String desc;
    private final MacroEnum contact;

    PaiJinMacroTypeEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String,MacroEnum> mappingResult(){
        Map<String,MacroEnum> data = new LinkedHashMap<>();
        for (PaiJinMacroTypeEnum value : PaiJinMacroTypeEnum.values()) {
            data.put(value.key,value.contact);
        }
        return data;
    }
}
