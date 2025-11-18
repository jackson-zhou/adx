package com.dezhong.adx.rtb.manager.xingyunnew.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author Szl
 * @date 2021/11/26 15:50
 */
@Getter
public enum XingYunNewMacroTypeEnum {
    __DOWN_POS_X__("__DOWN_POS_X__", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    __DOWN_POS_Y__("__DOWN_POS_Y__", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    __DOWN_AD_X__("__DOWN_AD_X__", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    __DOWN_AD_Y__("__DOWN_AD_Y__", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    __DIP_DOWN_AD_X__("__DIP_DOWN_AD_X__", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    __DIP_DOWN_AD_Y__("__DIP_DOWN_AD_Y__", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),


    __UP_POS_X__("__UP_POS_X__", MacroEnum.UP_X, "用户手指离开手机屏幕时的横坐标"),
    __UP_POS_Y__("__UP_POS_Y__", MacroEnum.UP_Y, "用户手指离开手机屏幕时的纵坐标"),
    __UP_AD_X__("__UP_AD_X__", MacroEnum.UP_X, "用户手指离开手机屏幕时的横坐标"),
    __UP_AD_Y__("__UP_AD_Y__", MacroEnum.UP_Y, "用户手指离开手机屏幕时的纵坐标"),
    __DIP_UP_AD_X__("__DIP_UP_AD_X__", MacroEnum.UP_X, "用户手指离开手机屏幕时的横坐标"),
    __DIP_UP_AD_Y__("__DIP_UP_AD_Y__", MacroEnum.UP_Y, "用户手指离开手机屏幕时的纵坐标"),


    WIDTH("__WIDTH__", MacroEnum.WIDTH,"实际⼴告位的宽，单位为像素"),
    HEIGHT("__HEIGHT__",MacroEnum.HEIGHT, "实际⼴告位的高，单位为像素"),

    __TS_SECOND__("__TS_SECOND__", MacroEnum.TS_S, "事件触发时间(单位：秒)"),
    __TS__("__TS__",MacroEnum.TS, "当前的时间戳,,单位毫秒（Unix时间戳13位）"),
    ;

    private final String key;
    private final String desc;
    private final MacroEnum contact;

    XingYunNewMacroTypeEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String,MacroEnum> mappingResult(){
        Map<String,MacroEnum> data = new LinkedHashMap<>();
        for (XingYunNewMacroTypeEnum value : XingYunNewMacroTypeEnum.values()) {
            data.put(value.key,value.contact);
        }
        return data;
    }
}
