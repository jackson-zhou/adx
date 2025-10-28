package com.dezhong.adx.rtb.manager.zhongmeng.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author Szl
 * @date 2021/11/26 15:50
 */
@Getter
public enum ZhongMengMacroTypeEnum {
    DOWN_X("_ABZMX_", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    DOWN_Y("_ABZMY_", MacroEnum.DOWN_Y, "用户手指按下时的纵坐标"),
    UP_X("_ABZCX_", MacroEnum.UP_X, "用户手指离开手机屏幕时的横坐标"),
    UP_Y("_ABZCY_", MacroEnum.UP_Y, "用户手指离开手机屏幕时的纵坐标"),

    _SBZMX_("_SBZMX_", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    _SBZMY_("_SBZMY_", MacroEnum.DOWN_Y, "用户手指按下时的纵坐标"),
    _SBZCX_("_SBZCX_", MacroEnum.UP_X, "用户手指离开手机屏幕时的横坐标"),
    _SBZCY_("_SBZCY_", MacroEnum.UP_Y, "用户手指离开手机屏幕时的纵坐标"),

    PNT_DOWN_X("_AZMX_",MacroEnum.PNT_DOWN_X, "⽤户⼿指按下时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_DOWN_Y("_AZMY_",MacroEnum.PNT_DOWN_Y, "⽤户⼿指按下时 y 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_UP_X("_AZCX_",MacroEnum.PNT_UP_X, "⽤户⼿指抬起时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_UP_Y("_AZCY_",MacroEnum.PNT_UP_Y, "⽤户⼿指抬起时 y 屏幕坐标 (以屏幕左上⾓作为原点的相对值)"),

    TS_S("_CURTIME_", MacroEnum.TS_S, "事件触发时间(单位：秒)"),
    TS("_ORIGINTIME_",MacroEnum.TS, "当前的时间戳,,单位毫秒（Unix时间戳13位）")
    ;

    private final String key;
    private final String desc;
    private final MacroEnum contact;

    ZhongMengMacroTypeEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String,MacroEnum> mappingResult(){
        Map<String,MacroEnum> data = new LinkedHashMap<>();
        for (ZhongMengMacroTypeEnum value : ZhongMengMacroTypeEnum.values()) {
            data.put(value.key,value.contact);
        }
        return data;
    }
}
