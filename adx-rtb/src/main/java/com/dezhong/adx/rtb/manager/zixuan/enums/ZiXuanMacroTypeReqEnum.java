package com.dezhong.adx.rtb.manager.zixuan.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author by cjf on 2021/05/26.
 */

public enum ZiXuanMacroTypeReqEnum {

    PRICE("__PRICE__", null, "成交价 以密文的方式传输 加密：先采用 AES/ECB/PKCS5Padding，再采用base64-url-safe 编码密钥：token"),
    WIDTH("__WIDTH__", MacroEnum.WIDTH, "实际⼴告位的宽度，单位为像素"),
    HEIGHT("__HEIGHT__", MacroEnum.HEIGHT, "实际⼴告位的⾼度，单位为像素"),
    DOWN_X("__DOWN_X__", MacroEnum.DOWN_X, "广告位左上角为坐标原点,用户手指按下时的横坐标"),
    DOWN_Y("__DOWN_Y__", MacroEnum.DOWN_Y, "广告位左上角为坐标原点,用户手指按下时的纵坐标"),
    UP_X("__UP_X__", MacroEnum.UP_X, "广告位左上角为坐标原点,用户手指离开时的横坐标"),
    UP_Y("__UP_Y__", MacroEnum.UP_Y, "广告位左上角为坐标原点,用户手指离开时的纵坐标"),
    AB_DOWN_X("__AB_DOWN_X__", MacroEnum.PNT_DOWN_X, "屏幕左上角为坐标原点,用户手指按下时的横坐标"),
    AB_DOWN_Y("__AB_DOWN_Y__", MacroEnum.PNT_DOWN_Y, "屏幕左上角为坐标原点,用户手指按下时的纵坐标"),
    AB_UP_X("__AB_UP_X__", MacroEnum.PNT_UP_X, "屏幕左上角为坐标原点,用户手指离开时的横坐标"),
    AB_UP_Y("__AB_UP_Y__", MacroEnum.PNT_UP_Y, "屏幕左上角为坐标原点,用户手指离开时的纵坐标"),
    DPLINK("__DPLINK__", null, "是否用 deeplink 唤醒， 1 ： 打开 deeplink， 2 ：打开落地页"),
    EVENT_TIME("__EVENT_TIME__", MacroEnum.TS_S, "时间戳，从 epoch (00:00:00 UTC on 1 January 1970)起的秒数"),
    CLICK_TIME_START("__CLICK_TIME_START__", MacroEnum.TS, "点击开始时间戳，从 epoch (00:00:00 UTC on 1 January 1970)起的毫秒数"),
    CLICK_TIME_END("__CLICK_TIME_END__", MacroEnum.TS, "点击结束时间戳，从 epoch (00:00:00 UTC on 1 January 1970)起的毫秒数"),
    CLICK_ID("__CLICK_ID__", null, "广点通二次下载类广告特有,参考特殊处理规则"),
    DURATION("__DURATION__", null, "视频总时长，单位为秒"),
    PLAY_BEGIN_TIME("__PLAY_BEGIN_TIME__", null, "视频播放开始时间，单位为秒。如果 视频从头开始播放，则为 0"),
    PLAY_END_TIME("__PLAY_END_TIME__", null, "视频播放结束时间，单位为秒。如果 视频播放到结尾，则等于视频总时长"),
    ;

    private final String key;
    private final String desc;
    private final MacroEnum contact;

    ZiXuanMacroTypeReqEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (ZiXuanMacroTypeReqEnum value : ZiXuanMacroTypeReqEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }
}
