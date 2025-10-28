package com.dezhong.adx.rtb.manager.zuiyou.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author Szl
 * @date 2021/01/03 14:15
 */
@Getter
public enum ZuiYouMacroTypeEnum {
    DOWN_X("__DOWN_X__", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    DOWN_Y("__DOWN_Y__", MacroEnum.DOWN_Y, "用户手指按下时的纵坐标"),
    UP_X("__UP_X__", MacroEnum.UP_X, "用户手指离开手机屏幕时的横坐标"),
    UP_Y("__UP_Y___", MacroEnum.UP_Y, "用户手指离开手机屏幕时的纵坐标"),
    SLD("__SLD__", MacroEnum.SLD, "用户手指离开手机屏幕时的纵坐标"),
    ;

    private final String key;
    private final String desc;
    private final MacroEnum contact;

    ZuiYouMacroTypeEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String,MacroEnum> mappingResult(){
        Map<String,MacroEnum> data = new LinkedHashMap<>();
        for (ZuiYouMacroTypeEnum value : ZuiYouMacroTypeEnum.values()) {
            data.put(value.key,value.contact);
        }
        return data;
    }
}
