package com.dezhong.adx.rtb.manager.baixun.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author Szl
 * @date 2021/11/26 15:50
 */
@Getter
public enum BaiXunMacroTypeEnum {
    DOWN_X("__clk_x__", MacroEnum.DOWN_X, "用户手指按下时的横坐标"),
    DOWN_Y("__clk_y__ ", MacroEnum.DOWN_Y, "用户手指按下时的纵坐标"),
    UP_X("__clk_up_x__", MacroEnum.UP_X, "用户手指离开手机屏幕时的横坐标"),
    UP_Y("__clk_up_y__", MacroEnum.UP_Y, "用户手指离开手机屏幕时的纵坐标"),
    WIDTH("__WIDTH__", MacroEnum.WIDTH,"实际⼴告位的宽，单位为像素"),
    HEIGHT("__HEIGHT__",MacroEnum.HEIGHT, "实际⼴告位的高，单位为像素"),
    PNT_DOWN_X("__clk_abs_x__",MacroEnum.PNT_DOWN_X, "⽤户⼿指按下时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_DOWN_Y("__clk_abs_y__",MacroEnum.PNT_DOWN_Y, "⽤户⼿指按下时 y 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_UP_X("__clk_up_abs_x__",MacroEnum.PNT_UP_X, "⽤户⼿指抬起时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值)"),
    PNT_UP_Y("__clk_up_abs_y__",MacroEnum.PNT_UP_Y, "⽤户⼿指抬起时 y 屏幕坐标 (以屏幕左上⾓作为原点的相对值)"),
    AUCTION_IMP_ID("__bid_id__",MacroEnum.AUCTION_ID, "__AUCTION_IMP_ID__	Impression ID，即BidRequest.imp.id")
    ;

    private final String key;
    private final String desc;
    private final MacroEnum contact;

    BaiXunMacroTypeEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String,MacroEnum> mappingResult(){
        Map<String,MacroEnum> data = new LinkedHashMap<>();
        for (BaiXunMacroTypeEnum value : BaiXunMacroTypeEnum.values()) {
            data.put(value.key,value.contact);
        }
        return data;
    }
}
