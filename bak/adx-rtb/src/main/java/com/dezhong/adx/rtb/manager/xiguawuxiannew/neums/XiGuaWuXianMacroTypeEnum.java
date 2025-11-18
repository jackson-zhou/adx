package com.dezhong.adx.rtb.manager.xiguawuxiannew.neums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author zby  2023/2/1 18:35
 */
@Getter
public enum XiGuaWuXianMacroTypeEnum {
    // 相对于素材
    DOWN_X("_DOWN_X_", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    DOWN_Y("_DOWN_Y_ ",MacroEnum.DOWN_Y, "用户手指按下时的纵坐标"),
    UP_X("_UP_X_", MacroEnum.UP_X, "用户手指离开手机屏幕时的横坐标"),
    UP_Y("_UP_Y_", MacroEnum.UP_Y, "用户手指离开手机屏幕时的纵坐标"),
    // 相对于屏幕
    ABS_D_X("_ABS_D_X_",MacroEnum.PNT_DOWN_X, "⽤户⼿指按下时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    ABS_D_Y("_ABS_D_Y_",MacroEnum.PNT_DOWN_Y, "⽤户⼿指按下时 y 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    ABS_U_X("_ABS_U_X_",MacroEnum.PNT_UP_X, "⽤户⼿指抬起时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    ABS_U_Y("_ABS_U_Y_",MacroEnum.PNT_UP_Y, "⽤户⼿指抬起时 y 屏幕坐标 (以屏幕左上⾓作为原点的相对值)"),

    WIDTH("_WIDTH_", MacroEnum.WIDTH,"实际⼴告位的宽，单位为像素"),
    HEIGHT("_HEIGHT_",MacroEnum.HEIGHT, "实际⼴告位的高，单位为像素"),
    TS_S("_SEC_", MacroEnum.TS_S, "事件触发时间(单位：秒)"),
    TS("_TS_",MacroEnum.TS, "当前的时间戳,,单位毫秒（Unix时间戳13位）"),
    AUCTION_PRICE("${AUCTION_PRICE}",MacroEnum.AUCTION_PRICE, "广告胜出后的结算价格，单位：分"),
    ;

    private final String key;
    private final String desc;
    private final MacroEnum contact;

    XiGuaWuXianMacroTypeEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }
    public static Map<String,MacroEnum> mappingResult(){
        Map<String,MacroEnum> data = new LinkedHashMap<>();
        for (XiGuaWuXianMacroTypeEnum value : XiGuaWuXianMacroTypeEnum.values()) {
            data.put(value.getKey(),value.getContact());
        }
        return data;
    }
}
