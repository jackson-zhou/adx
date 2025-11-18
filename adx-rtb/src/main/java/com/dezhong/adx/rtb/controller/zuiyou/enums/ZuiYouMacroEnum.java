package com.dezhong.adx.rtb.controller.zuiyou.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author by cjf on 2021/05/29.
 */
public enum ZuiYouMacroEnum {
    AUCTION_PRICE("__WIN_PRICE_SECURE__", MacroEnum.AUCTION_PRICE,"广告胜出后的结算价格，单位：分"),
    ;
    private final String key;
    private final String desc;
    private final MacroEnum contact;

    ZuiYouMacroEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (ZuiYouMacroEnum value : ZuiYouMacroEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }

}
