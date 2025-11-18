package com.dezhong.adx.rtb.manager.szyd.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author Szl
 * @date 2021/11/26 15:50
 */
@Getter
public enum SZYDMacroTypeEnum {
    DOWN_X("_ABZMX_", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    DOWN_Y("_ABZMY_", MacroEnum.DOWN_Y, "用户手指按下时的纵坐标"),
    UP_X("_ABZCX_", MacroEnum.UP_X, "用户手指离开手机屏幕时的横坐标"),
    UP_Y("_ABZCY_", MacroEnum.UP_Y, "用户手指离开手机屏幕时的纵坐标"),
    WIDTH("_WIDTH_", MacroEnum.WIDTH,"实际⼴告位的宽，单位为像素"),
    HEIGHT("_HEIGHT_",MacroEnum.HEIGHT, "实际⼴告位的高，单位为像素"),
    PNT_DOWN_X("_SBZMX_",MacroEnum.PNT_DOWN_X, "⽤户⼿指按下时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_DOWN_Y("_SBZMY_",MacroEnum.PNT_DOWN_Y, "⽤户⼿指按下时 y 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_UP_X("_SBZCX_",MacroEnum.PNT_UP_X, "⽤户⼿指抬起时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_UP_Y("_SBZCY_",MacroEnum.PNT_UP_Y, "⽤户⼿指抬起时 y 屏幕坐标 (以屏幕左上⾓作为原点的相对值)"),
    TS_S("_ORIGINTIME_S_", MacroEnum.TS_S, "事件触发时间(单位：秒)"),
    TS("_ORIGINTIME_",MacroEnum.TS, "当前的时间戳,,单位毫秒（Unix时间戳13位）"),
    ;

    private final String key;
    private final String desc;
    private final MacroEnum contact;

    SZYDMacroTypeEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String,MacroEnum> mappingResult(){
        Map<String,MacroEnum> data = new LinkedHashMap<>();
        for (SZYDMacroTypeEnum value : SZYDMacroTypeEnum.values()) {
            data.put(value.key,value.contact);
        }
        return data;
    }
}
