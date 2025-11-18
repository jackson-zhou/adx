package com.dezhong.adx.rtb.manager.zyyd.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author Szl
 * @date 2021/11/26 15:50
 */
@Getter
public enum ZyydMacroTypeEnum {
    UP_X("{UP_X}", MacroEnum.UP_X, "用户弹起时相对于 素材 的 X 坐标"),
    UP_Y("{UP_Y}", MacroEnum.UP_Y, "用户弹起时相对于 素材 的 Y 坐标"),
    DOWN_X("{DOWN_X}", MacroEnum.DOWN_X, "用户按下时相对于 素材 的 X 坐标"),
    DOWN_Y("{DOWN_Y}", MacroEnum.DOWN_Y, "用户按下时相对于 素材 的 Y 坐标"),
    TS_S("{TS_S}", MacroEnum.TS_S, "当前的时间戳，单位秒（Unix时间戳）"),
    TS("{TS_M}", MacroEnum.TS, "执行上报操作时的时间戳，毫秒");

    private final String key;
    private final String desc;
    private final MacroEnum contact;

    ZyydMacroTypeEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (ZyydMacroTypeEnum value : ZyydMacroTypeEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }
}
