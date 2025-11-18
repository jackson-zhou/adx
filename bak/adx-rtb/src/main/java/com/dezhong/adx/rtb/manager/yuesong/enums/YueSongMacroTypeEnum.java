package com.dezhong.adx.rtb.manager.yuesong.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

@Getter
public enum YueSongMacroTypeEnum {
    TS("__TIME__",null,"执行上报操作的时候，客户端当前的时间戳，精确到毫秒"),
    WIDTH("__WIDTH__",MacroEnum.WIDTH,"广告位实际展示在手机屏幕上的宽度"),
    HEIGHT("__HEIGHT__",MacroEnum.HEIGHT,"广告位实际展示在手机屏幕上的高度"),
    DOWN_X("__DOWN_X__",MacroEnum.DOWN_X,"手指按下屏幕时候，相对于广告位的 x 坐标，广告位的左顶点为(0,0)"),
    DOWN_Y("__DOWN_Y__",MacroEnum.DOWN_Y,"手指按下屏幕时候，相对于广告位的 y 坐标，广告位的左顶点为(0,0)"),
    UP_X("__UP_X__",MacroEnum.UP_X,"手指离开屏幕时候，相对于广告位的 x 坐标，广告位的左顶点为(0,0)"),
    UP_Y("__UP_Y__",MacroEnum.UP_Y,"手指离开屏幕时候，相对于广告位的 y 坐标，广告位的左顶点为(0,0)"),
    PNT_DOWN_X("__AD_DOWN_X__",MacroEnum.PNT_DOWN_X,"手指按下屏幕时候，在屏幕上的绝对 x 坐标，屏幕的左顶点为(0,0)"),
    PNT_DOWN_Y("__AD_DOWN_Y__",MacroEnum.PNT_DOWN_Y,"手指按下屏幕时候，在屏幕上的绝对 y 坐标，屏幕的左顶点为(0,0)"),
    PNT_UP_X("__AD_UP_X__",MacroEnum.PNT_UP_X,"手指离开屏幕时候，在屏幕上的绝对 x 坐标，屏幕的左顶点为(0,0)"),
    PNT_UP_Y("__AD_UP_Y__",MacroEnum.PNT_UP_Y,"手指离开屏幕时候，在屏幕上的绝对 y 坐标，屏幕的左顶点为(0,0)"),
    CLICK_ID("__CLICK_ID__",null,"把 data 数据获取到的 clickid，进行宏替换，下文会详细解说"),
    PRICE("$PRICE$",null,"竞价成功上报宏,单位(元)");

    private final String key;
    private final String desc;
    private final MacroEnum contact;

    YueSongMacroTypeEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String,MacroEnum> mappingResult(){
        Map<String,MacroEnum> data = new LinkedHashMap<>();
        for (YueSongMacroTypeEnum value : YueSongMacroTypeEnum.values()) {
            data.put(value.key,value.contact);
        }
        return data;
    }
}
