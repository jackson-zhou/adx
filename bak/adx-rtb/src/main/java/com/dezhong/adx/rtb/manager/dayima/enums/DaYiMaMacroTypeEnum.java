package com.dezhong.adx.rtb.manager.dayima.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author Szl
 * @date 2021/01/03 14:15
 */
@Getter
public enum DaYiMaMacroTypeEnum {
    DOWN_X("{DOWN_X}", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    DOWN_Y("{DOWN_Y}", MacroEnum.DOWN_Y, "用户手指按下时的纵坐标"),
    UP_X("{UP_X}", MacroEnum.UP_X, "用户手指离开手机屏幕时的横坐标"),
    UP_Y("{UP_Y}", MacroEnum.UP_Y, "用户手指离开手机屏幕时的纵坐标"),
    TS("{TIME}", MacroEnum.TS, "当前的时间戳,,单位毫秒（Unix时间戳13位）"),
    PNT_DOWN_X("{D_DOWN_X}", MacroEnum.PNT_DOWN_X, "⽤户⼿指按下时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_DOWN_Y("{D_DOWN_Y}", MacroEnum.PNT_DOWN_Y, "⽤户⼿指按下时 y 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_UP_X("{D_UP_X}", MacroEnum.PNT_UP_X, "⽤户⼿指抬起时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_UP_Y("{D_UP_Y}", MacroEnum.PNT_UP_Y, "⽤户⼿指抬起时 y 屏幕坐标 (以屏幕左上⾓作为原点的相对值)"),
    ;

    private final String key;
    private final String desc;
    private final MacroEnum contact;

    DaYiMaMacroTypeEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String,MacroEnum> mappingResult(){
        Map<String,MacroEnum> data = new LinkedHashMap<>();
        for (DaYiMaMacroTypeEnum value : DaYiMaMacroTypeEnum.values()) {
            data.put(value.key,value.contact);
        }
        return data;
    }
}
