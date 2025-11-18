package com.dezhong.adx.rtb.controller.hupu.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author by cjf on 2021/05/29.
 */
public enum HuPuMacroEnum {
    AUCTION_PRICE("${AUCTION_PRICE}", MacroEnum.AUCTION_PRICE,"广告胜出后的结算价格，单位：分"),
    AUCTION_ID("${AUCTION_ID}", MacroEnum.AUCTION_ID,"Bid Request ID，即BidRequest.id"),
    AUCTION_BID_ID("${AUCTION_BID_ID}", MacroEnum.AUCTION_BID_ID,"Bid Response ID per request，即BidResponse.bidid"),
    AUCTION_IMP_ID("${AUCTION_IMP_ID}", MacroEnum.AUCTION_IMP_ID,"__AUCTION_IMP_ID__	Impression ID，即BidRequest.imp.id");
    ;
    private final String key;
    private final String desc;
    private final MacroEnum contact;

    HuPuMacroEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (HuPuMacroEnum value : HuPuMacroEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }

}
