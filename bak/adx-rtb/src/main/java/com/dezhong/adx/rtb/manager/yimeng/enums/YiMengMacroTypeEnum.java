package com.dezhong.adx.rtb.manager.yimeng.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author Szl
 * @date 2021/11/26 15:50
 */
@Getter
public enum YiMengMacroTypeEnum {
    DOWN_X("__DOWN_X__", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    DOWN_Y("__DOWN_Y__ ", MacroEnum.DOWN_Y, "用户手指按下时的纵坐标"),
    UP_X("__UP_X__", MacroEnum.UP_X, "用户手指离开手机屏幕时的横坐标"),
    UP_Y("__UP_Y__", MacroEnum.UP_Y, "用户手指离开手机屏幕时的纵坐标"),
    UP_MX("__UP_MX__", MacroEnum.UP_X, "用户手指离开手机屏幕时的横坐标"),
    UP_MY("__UP_MY__", MacroEnum.UP_Y, "用户手指离开手机屏幕时的纵坐标"),
    WIDTH("__WIDTH__", MacroEnum.WIDTH,"实际⼴告位的宽，单位为像素"),
    REDWIDTH("__RED_WIDTH__", MacroEnum.WIDTH,"实际⼴告位的宽，单位为像素"),
    HEIGHT("__HEIGHT__",MacroEnum.HEIGHT, "实际⼴告位的高，单位为像素"),
    REDHEIGHT("__RED_HRIGHT__",MacroEnum.HEIGHT, "实际⼴告位的高，单位为像素"),
    TS("__TS__",MacroEnum.TS, "当前的时间戳,,单位毫秒（Unix时间戳13位）"),
    ;

    private final String key;
    private final String desc;
    private final MacroEnum contact;

    YiMengMacroTypeEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String,MacroEnum> mappingResult(){
        Map<String,MacroEnum> data = new LinkedHashMap<>();
        for (YiMengMacroTypeEnum value : YiMengMacroTypeEnum.values()) {
            data.put(value.key,value.contact);
        }
        return data;
    }
}
