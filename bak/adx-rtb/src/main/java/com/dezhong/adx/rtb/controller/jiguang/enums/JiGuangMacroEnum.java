package com.dezhong.adx.rtb.controller.jiguang.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author by szl on 2022/06/07 10:24:34:123.
 */
public enum JiGuangMacroEnum {
    AUCTION_PRICE("__PRICE__", MacroEnum.AUCTION_PRICE,"广告胜出后的结算价格，单位：分"),
    AUCTION_ID("__REQ_ID__", MacroEnum.AUCTION_ID,"Bid Request ID，即BidRequest.id"),
    AUCTION_BID_ID("__BID_ID__", MacroEnum.AUCTION_BID_ID,"Bid Response ID per request，即BidResponse.bidid"),
    AUCTION_IMP_ID("__IMPRESSION_ID__", MacroEnum.AUCTION_IMP_ID,"__AUCTION_IMP_ID__	Impression ID，即BidRequest.imp.id"),
    TS("__TS__", MacroEnum.TS,"当前的时间戳,,单位毫秒（Unix时间戳13位）"),
    ;
    private final String key;
    private final String desc;
    private final MacroEnum contact;

    JiGuangMacroEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (JiGuangMacroEnum value : JiGuangMacroEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }

}
