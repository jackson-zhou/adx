package com.dezhong.adx.rtb.manager.sanliuling.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author Szl
 * @date 2021/11/26 15:50
 */
@Getter
public enum SanliulingMacroTypeEnum {
    UP_X("__UPX__", MacroEnum.UP_X, "用户弹起时相对于 素材 的 X 坐标"),
    UP_Y("__UPY__", MacroEnum.UP_Y, "用户弹起时相对于 素材 的 Y 坐标"),
    DOWN_X("__DOWNX__", MacroEnum.DOWN_X, "用户按下时相对于 素材 的 X 坐标"),
    DOWN_Y("__DOWNY__", MacroEnum.DOWN_Y, "用户按下时相对于 素材 的 Y 坐标"),
    WIDTH("__WIDTH__", MacroEnum.WIDTH, "实际⼴告位的宽，单位为像素"),
    HEIGHT("__HEIGHT__", MacroEnum.HEIGHT,"实际⼴告位的高，单位为像素"),
    TS_S("__EVENT_TIME_SEC__", MacroEnum.TS_S, "当前的时间戳，单位秒（Unix时间戳）"),
    TS("__EVENT_TIME__", MacroEnum.TS, "执行上报操作时的时间戳，毫秒");

    private final String key;
    private final String desc;
    private final MacroEnum contact;

    SanliulingMacroTypeEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (SanliulingMacroTypeEnum value : SanliulingMacroTypeEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }
}
