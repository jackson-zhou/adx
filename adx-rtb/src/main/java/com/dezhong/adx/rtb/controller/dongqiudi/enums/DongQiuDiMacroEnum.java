package com.dezhong.adx.rtb.controller.dongqiudi.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author by cjf on 2021/05/29.
 */
public enum DongQiuDiMacroEnum {
    TS("__TS__", MacroEnum.TS, "发起或者执行上报事件动作时，手机客户端的当前时间戳，精确到毫秒(ms)"),
    TSE("__TSE__", MacroEnum.TS_S, "发起或者执行上报事件动作时，手机客户端的当前时间戳，精确到秒(s)"),
    CTS("__CTS__", null, "发生点击事件时，手机客户端的当前时间戳，精确到毫秒(ms)"),
    CTSE("__CTSE__", null, "发生点击事件时，手机客户端的当前时间戳，精确到秒(s)"),
    VD("__VD__", null, "当视频上报事件发生时，此时视频已经播放完成的时间长度"),
    STS("__STS__", null, "当事件发生时，客户端的当前时间，精确到毫秒(ms)"),
    ETS("__ETS__", null, "当事件结束时，客户端的当前时间，精确到毫秒(ms)"),
    STSE("__STSE__", null, "当事件发生时，客户端的当前时间，精确到秒钟(s)"),
    ETSE("__ETSE__", null, "当事件结束时，客户端的当前时间，精确到秒钟(s)"),
    AZMX("__AZMX__", MacroEnum.DOWN_X, "鼠标或手指触碰或点击屏幕时，触点相对于广告内区域坐标系下的横坐标 ( X )"),
    AZMY("__AZMY__", MacroEnum.DOWN_Y, "鼠标或手指触碰或点击屏幕时，触点相对于广告内区域坐标系下的纵坐标 ( Y )"),
    DSMX("__DSMX__", MacroEnum.PNT_DOWN_X, "鼠标或手指触碰或点击屏幕时，触点相对于屏幕区域坐标系下的横坐标 ( X )"),
    DSMY("__DSMY__", MacroEnum.PNT_DOWN_Y, "鼠标或手指触碰或点击屏幕时，触点相对于屏幕区域坐标系下的纵坐标 ( Y )"),
    AZMTS("__AZMTS__", null, "鼠标或手指触碰或点击屏幕时，客户端的当前时间，精确到毫秒(ms)"),
    AZCX("__AZCX__", MacroEnum.UP_X, "完成点击动作后，鼠标或手指离开手机屏幕时，触点相对于广告内区域坐标系下的横坐标 ( X )"),
    AZCY("__AZCY__", MacroEnum.UP_Y, "完成点击动作后，鼠标或手指离开手机屏幕时，触点相对于广告内区域坐标系下的纵坐标 ( Y )"),
    DSCX("__DSCX__", MacroEnum.PNT_UP_X, "完成点击动作后，鼠标或手指离开手机屏幕时，触点相对于屏幕区域坐标系下的横坐标 ( X )"),
    DSCY("__DSCY__", MacroEnum.PNT_UP_Y, "完成点击动作后，鼠标或手指离开手机屏幕时，触点相对于屏幕区域坐标系下的纵坐标 ( Y )"),
    AZCTS("__AZCTS__", null, "完成点击动作后，鼠标或手指离开手机屏幕时，客户端的当前时间，精确到毫秒(ms)"),
    AMVW("__AMVW__", MacroEnum.WIDTH, "展示广告区域在手机客户端屏幕展示时的时间尺寸宽度"),
    AMVH("__AMVH__", MacroEnum.HEIGHT, "展示广告区域在手机客户端屏幕展示时的时间尺寸高度"),
    ;
    private final String key;
    private final String desc;
    private final MacroEnum contact;

    DongQiuDiMacroEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (DongQiuDiMacroEnum value : DongQiuDiMacroEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }

}
