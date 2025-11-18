package com.dezhong.adx.rtb.controller.fanwei.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author by cjf on 2021/05/29.
 */
public enum FanWeiMacroEnum {
    AUCTION_PRICE("__PRICE__", MacroEnum.AUCTION_PRICE,"广告胜出后的结算价格，单位：分"),
    DOWN_X("__FTXAMCX__", MacroEnum.DOWN_X,"广告胜出后的结算价格，单位：分"),
    DOWN_Y("__FTXAMCY__", MacroEnum.DOWN_Y,"广告胜出后的结算价格，单位：分"),
    UP_X("__FTXAZCX__", MacroEnum.UP_X,"广告胜出后的结算价格，单位：分"),
    UP_Y("__FTXAZCY__", MacroEnum.UP_Y,"广告胜出后的结算价格，单位：分"),
    ;
    private final String key;
    private final String desc;
    private final MacroEnum contact;

    FanWeiMacroEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (FanWeiMacroEnum value : FanWeiMacroEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }

}
