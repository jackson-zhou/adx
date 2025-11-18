package com.dezhong.adx.rtb.manager.ltmb.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author Szl
 * @date 2021/11/26 15:50
 */
@Getter
public enum LtmbMacroTypeEnum {
    DOWN_X("_DOWNX_", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    DOWN_Y("_DOWNY_", MacroEnum.DOWN_Y, "用户手指按下时的纵坐标"),

    UP_X("_C_UP_X_", MacroEnum.UP_X, "用户手指离开手机屏幕时的横坐标"),
    UP_Y("_C_UP_Y_", MacroEnum.UP_Y, "用户手指离开手机屏幕时的纵坐标"),
    DPUP_X("_DP_UP_X_", MacroEnum.UP_X, "用户手指离开手机屏幕时的横坐标"),
    DPUP_Y("_DP_UP_Y_", MacroEnum.UP_Y, "用户手指离开手机屏幕时的纵坐标"),

    WIDTH("_SLOTX_", MacroEnum.WIDTH,"实际⼴告位的宽，单位为像素"),
    HEIGHT("_SLOTY_",MacroEnum.HEIGHT, "实际⼴告位的高，单位为像素"),

    TS_S("_TS_", MacroEnum.TS_S, "事件触发时间(单位：秒)"),
    TS("_MTS_",MacroEnum.TS, "当前的时间戳,,单位毫秒（Unix时间戳13位）"),
    ;

    private final String key;
    private final String desc;
    private final MacroEnum contact;

    LtmbMacroTypeEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String,MacroEnum> mappingResult(){
        Map<String,MacroEnum> data = new LinkedHashMap<>();
        for (LtmbMacroTypeEnum value : LtmbMacroTypeEnum.values()) {
            data.put(value.key,value.contact);
        }
        return data;
    }
}
