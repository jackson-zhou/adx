package com.dezhong.adx.rtb.controller.fangge.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author by cjf on 2021/05/29.
 */
public enum FangGeMacroEnum {
    AUCTION_PRICE("__FPRICE__", MacroEnum.AUCTION_PRICE,"广告胜出后的结算价格，单位：分"),
    DOWN_X("__AUCTION_DX__", MacroEnum.DOWN_X,"广告胜出后的结算价格，单位：分"),
    DOWN_Y("__AUCTION_DY__", MacroEnum.DOWN_Y,"广告胜出后的结算价格，单位：分"),
    UP_X("__AUCTION_UX__", MacroEnum.UP_X,"广告胜出后的结算价格，单位：分"),
    UP_Y("__AUCTION_UY__", MacroEnum.UP_Y,"广告胜出后的结算价格，单位：分"),
    ;
    private final String key;
    private final String desc;
    private final MacroEnum contact;

    FangGeMacroEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (FangGeMacroEnum value : FangGeMacroEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }

}
