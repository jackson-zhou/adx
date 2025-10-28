package com.dezhong.adx.rtb.manager.fengfei.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author Szl
 * @date 2021/11/26 15:50
 */
@Getter
public enum FengFeiMacroTypeEnum {
    DOWN_X("__CLICK_DOWN_X__", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    DOWN_Y("__CLICK_DOWN_Y__", MacroEnum.DOWN_Y, "用户手指按下时的纵坐标"),
    UP_X("__CLICK_UP_X__", MacroEnum.UP_X, "用户手指离开手机屏幕时的横坐标"),
    UP_Y("__CLICK_UP_Y__", MacroEnum.UP_Y, "用户手指离开手机屏幕时的纵坐标"),
    TS_S("__TS_S__", MacroEnum.TS_S, "事件触发时间(单位：秒)"),
    TS("__TS_MS__",MacroEnum.TS, "当前的时间戳,,单位毫秒（Unix时间戳13位）"),
    ;

    private final String key;
    private final String desc;
    private final MacroEnum contact;

    FengFeiMacroTypeEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String,MacroEnum> mappingResult(){
        Map<String,MacroEnum> data = new LinkedHashMap<>();
        for (FengFeiMacroTypeEnum value : FengFeiMacroTypeEnum.values()) {
            data.put(value.key,value.contact);
        }
        return data;
    }
}
