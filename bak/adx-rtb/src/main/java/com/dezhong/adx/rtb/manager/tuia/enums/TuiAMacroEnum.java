package com.dezhong.adx.rtb.manager.tuia.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * see MacroEnum
 */
@Getter
public enum TuiAMacroEnum {
        DOWN_X("__DOWN_X__",MacroEnum.DOWN_X,"用户手指按下时的横坐标. 适用位置:落地页、点击监测"),
        DOWN_Y("__DOWN_Y__",MacroEnum.DOWN_Y,"用户手指按下时的纵坐标. 适用位置:落地页、点击监测"),
        UP_X("__UP_X__",MacroEnum.UP_X,"用户手指离开设备屏幕时的横坐标 适用位置:落地页、点击监测"),
        UP_Y("__UP_Y__",MacroEnum.UP_Y,"用户手指离开设备屏幕时的纵坐标 适用位置:落地页、点击监测"),
        MS_EVENT_SEC("__MS_EVENT_SEC__",MacroEnum.TS_S,"客户端触发时间戳(单位:秒) 适用位置:落地页、点击监测"),
        MS_EVENT_MSEC("__MS_EVENT_MSEC__",MacroEnum.TS,"客户端触发时间戳(单位:毫秒) 适用位置:落地页、点击监测"),
    ;
    private final String key;
    private final String desc;
    private final MacroEnum contact;

    TuiAMacroEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (TuiAMacroEnum value : TuiAMacroEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }
}
