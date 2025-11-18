package com.dezhong.adx.rtb.controller.sanliuling.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author by cjf on 2021/05/29.
 */
public enum SanLiuLingMacroEnum {
    AUCTION_PRICE("__win_price__", MacroEnum.AUCTION_PRICE, "广告胜出后的结算价格，单位：分"),
    __utc_end_ts__("__utc_end_ts__", MacroEnum.TS_S, "当前的时间戳,,单位毫秒（Unix时间戳13位）"),
    __utc_tms__("__utc_tms__", MacroEnum.TS, "当前的时间戳,,单位毫秒（Unix时间戳13位）"),
    __utc_end_tms__("__utc_end_tms__", MacroEnum.TS, "当前的时间戳,,单位毫秒（Unix时间戳13位）"),
    DOWN_X("__down_x__", MacroEnum.DOWN_X, "用户手指按下时的X坐标，广告位左上角为坐标原点"),
    DOWN_Y("__down_y__", MacroEnum.DOWN_Y, "用户手指按下时的Y坐标，广告位左上角为坐标原点"),
    UP_X("__up_x__", MacroEnum.UP_X, "⽤户⼿指抬起时 x 相对坐标(以⼴告位左上⾓作为原点的相对值)"),
    UP_Y("__up_y__", MacroEnum.UP_Y, "⽤户⼿指抬起时 y 相对坐标(以⼴告位左上⾓作为原点的相对值)"),
    WIDTH("__width__", MacroEnum.WIDTH,"实际⼴告位的宽，单位为像素"),
    HEIGHT("__height__", MacroEnum.HEIGHT,"实际⼴告位的高，单位为像素"),
    ;
    private final String key;
    private final String desc;
    private final MacroEnum contact;

    SanLiuLingMacroEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (SanLiuLingMacroEnum value : SanLiuLingMacroEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }

}
