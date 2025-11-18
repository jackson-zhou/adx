package com.dezhong.adx.rtb.controller.baidu.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author by cjf on 2021/05/29.
 */
public enum BaiDuMacroEnum {
    AUCTION_PRICE("%%PRICE%%", MacroEnum.AUCTION_PRICE,"广告胜出后的结算价格，单位：分"),
    AUCTION_ID("%%ID%%", MacroEnum.AUCTION_ID,"Bid Request ID，即BidRequest.id"),
    ;
    private final String key;
    private final String desc;
    private final MacroEnum contact;

    BaiDuMacroEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (BaiDuMacroEnum value : BaiDuMacroEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }

}
