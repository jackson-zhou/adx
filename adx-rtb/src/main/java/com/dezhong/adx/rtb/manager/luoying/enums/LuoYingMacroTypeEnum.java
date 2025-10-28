package com.dezhong.adx.rtb.manager.luoying.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author Szl
 * @date 2021/11/26 15:50
 */
@Getter
public enum LuoYingMacroTypeEnum {
    DOWN_X("__AD_DOWN_X__", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    DOWN_Y("__AD_DOWN_Y__", MacroEnum.DOWN_Y, "用户手指按下时的纵坐标"),
    UP_X("__AD_UP_X__", MacroEnum.UP_X, "用户手指离开手机屏幕时的横坐标"),
    UP_Y("__AD_UP_Y__", MacroEnum.UP_Y, "用户手指离开手机屏幕时的纵坐标"),

    PNT_DOWN_X("__DOWN_X__", MacroEnum.PNT_DOWN_X, "⽤户⼿指按下时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
//    PNT_DOWN_Y("__DOWN_Y__", MacroEnum.PNT_DOWN_Y, "⽤户⼿指按下时 y 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_UP_X("__UP_X__", MacroEnum.PNT_UP_X, "⽤户⼿指抬起时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
//    PNT_UP_Y("__UP_Y__", MacroEnum.UP_Y, "⽤户⼿指抬起时 y 屏幕坐标 (以屏幕左上⾓作为原点的相对值)"),

    WIDTH("__BC_WIDTH__", MacroEnum.WIDTH, "实际⼴告位的宽，单位为像素"),
    HEIGHT("__BC_HEIGHT__", MacroEnum.HEIGHT, "实际⼴告位的高，单位为像素"),

    DP_WIDTH("__BC_DP_WIDTH__", MacroEnum.DP_WIDTH, "实际广告位的宽（完整广告位区域，不只是素材展示区域）"),
    DP_HEIGHT("__BC_DP_HEIGHT__", MacroEnum.DP_HEIGHT, "实际广告位的高（完整广告位区域，不只是素材展示区域）"),

    DP_DOWN_X("__DP_DOWN_X__", MacroEnum.DP_DOWN_X, "用户手指按下时的X坐标，广告位左上角为坐标原点"),
    DP_DOWN_Y("__DP_DOWN_Y__", MacroEnum.DP_DOWN_Y, "用户手指按下时的Y坐标，广告位左上角为坐标原点"),
    DP_UP_X("__DP_UP_X__", MacroEnum.DP_UP_X, "⽤户⼿指抬起时 x 相对坐标(以⼴告位左上⾓作为原点的相对值)"),
    DP_UP_Y("__DP_UP_Y__", MacroEnum.DP_UP_Y, "⽤户⼿指抬起时 y 相对坐标(以⼴告位左上⾓作为原点的相对值)"),

    TS("__BC_TIME__", MacroEnum.TS, "当前的时间戳,,单位毫秒（Unix时间戳13位）"),
    EVENT_TIME_MS("__BC_SEC_TIME__", MacroEnum.TS, "当前的时间戳,,单位毫秒（Unix时间戳13位）"),
    ;

    private final String key;
    private final String desc;
    private final MacroEnum contact;

    LuoYingMacroTypeEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (LuoYingMacroTypeEnum value : LuoYingMacroTypeEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }
}
