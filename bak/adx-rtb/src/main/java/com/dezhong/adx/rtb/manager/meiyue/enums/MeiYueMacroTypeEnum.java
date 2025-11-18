package com.dezhong.adx.rtb.manager.meiyue.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author Szl
 * @date 2021/11/26 15:50
 */
@Getter
public enum MeiYueMacroTypeEnum {
    WIDTH("__WIDTH__", MacroEnum.WIDTH, "实际⼴告位的宽，单位为像素"),
    HEIGHT("__HEIGHT__", MacroEnum.HEIGHT, "实际⼴告位的高，单位为像素"),
    DOWN_X("__DOWN_X__", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    DOWN_Y("__DOWN_Y__", MacroEnum.DOWN_Y, "用户手指按下时的纵坐标"),
    UP_X("__UP_X__", MacroEnum.UP_X, "⽤户⼿指抬起时 x 相对坐标(以⼴告位左上⾓作为原点的相对值)"),
    UP_Y("__UP_Y__", MacroEnum.UP_Y, "⽤户⼿指抬起时 y 相对坐标(以⼴告位左上⾓作为原点的相对值)"),
    PNT_DOWN_X("__DOWN_OFFSET_X__", MacroEnum.PNT_DOWN_X, "⽤户⼿指按下时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_DOWN_Y("__DOWN_OFFSET_Y__", MacroEnum.PNT_DOWN_Y, "⽤户⼿指按下时 y 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_UP_X("__UP_OFFSET_X__", MacroEnum.PNT_UP_X, "⽤户⼿指抬起时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_UP_Y("__UP_OFFSET_Y__", MacroEnum.PNT_UP_Y, "⽤户⼿指抬起时 y 屏幕坐标 (以屏幕左上⾓作为原点的相对值)"),
    TS("__TSM__", MacroEnum.TS, "当前的时间戳,,单位毫秒（Unix时间戳13位）"),
    TS_S("__TS__", MacroEnum.TS_S,"当前的时间戳，单位秒（Unix时间戳）"),
    ;

    private final String key;
    private final String desc;
    private final MacroEnum contact;

    MeiYueMacroTypeEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (MeiYueMacroTypeEnum value : MeiYueMacroTypeEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }
}
