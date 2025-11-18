package com.dezhong.adx.rtb.manager.jugao.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;

import java.util.LinkedHashMap;
import java.util.Map;


public enum JuGaoMacroTypeEnum {

    ABZMX("__ABZMX__", MacroEnum.PNT_DOWN_X, "相对与屏幕的（0,0）点坐标的点击位置(x,y); 代表点击触发 x 坐标的实际值"),
    ABZMY("__ABZMY__", MacroEnum.PNT_DOWN_Y, "相对与屏幕的（0,0）点坐标的点击位置(x,y); 代表点击触发 y 坐标的实际值"),
    ABZCX("__ABZCX__", MacroEnum.PNT_UP_X, "相对与屏幕的（0,0）点坐标的点击位置(x,y); 代表点击结束 x 坐标的实际值"),
    ABZCY("__ABZCY__", MacroEnum.PNT_UP_Y, "相对与屏幕的（0,0）点坐标的点击位置(x,y); 代表点击结束 y 坐标的实际值"),
    EVENT_TIME_START("__EVENT_TIME_START__", null, "事件触发的时间戳(并不特指点击上报)，单位毫秒,例如，例曝光上报 ,为当前时间戳，落地页与点击 上报，为用户点击广告按下屏幕的时刻"),
    EVENT_TIME_END("__EVENT_TIME_END__", null, "事件结束的时间戳，单位毫秒， 例如，落地页与点击上报，为用户点击广告离开屏幕的时刻"),
    VIDEO_DURATION("__VIDEO_DURATION__", null, "仅在视频广告应答出现，点击视频时的播放时长，单位秒"),
    CLICKID("__CLICKID__", null, "值来源于 adct=4 时请求 clickurl 获取到的响应内容，用于追踪转 化效果"),
    CLICK_DOWN_X("__CLICK_DOWN_X__", MacroEnum.DOWN_X, "相对与广告位左上角的点击位置 (x,y); 代表点击触发 x 坐标的实际值"),
    CLICK_DOWN_Y("__CLICK_DOWN_Y__", MacroEnum.DOWN_Y, "相对与广告位左上角的点击位置 (x,y); 代表点击触发 y 坐标的实际值 坐标的实际值"),
    CLICK_UP_X("__CLICK_UP_X__", MacroEnum.UP_X, "相对与广告位左上角的点击位置 (x,y); 代表点击结束 x 坐标的实际值"),
    CLICK_UP_Y("__CLICK_UP_Y__", MacroEnum.UP_Y, "相对与广告位左上角的点击位置 (x,y); 代表点击结束 y 坐标的实际值"),
    TS("__TS__", MacroEnum.TS, "执行时间戳秒级以屏幕左上角坐标为原点,广告展"),
    SHOW_LUX("__SHOW_LUX__", MacroEnum.PNT_DOWN_X, "示区域左上角横坐标 以屏幕左上角坐标为原点,广告展"),
    SHOW_LUY("__SHOW_LUY__", MacroEnum.PNT_DOWN_Y, "示区域左上角纵坐标以屏幕左上角坐标为原点,广告展"),
    SHOW_RDX("__SHOW_RDX__", MacroEnum.PNT_UP_X, "示区域右下角横坐标 以屏幕左上角坐标为原点,广告展"),
    SHOW_RDY("__SHOW_RDY__", MacroEnum.PNT_UP_Y, "示区域右下角纵坐标以屏幕左上角坐标为原点,广告按"),
    DP_WIDTH("__DP_WIDTH__", MacroEnum.WIDTH, "广告位的宽度，单位为逻辑像素"),
    DP_HEIGHT("__DP_HEIGHT__", MacroEnum.HEIGHT, "广告位的高度，单位为逻辑像素"),
    DP_DOWN_X("__DP_DOWN_X__", MacroEnum.DOWN_X, "手指按下时的 x 坐标(相对于素材左上顶点), 单位为逻辑像素（dp）"),
    DP_DOWN_Y("__DP_DOWN_Y__", MacroEnum.DOWN_Y, "手指按下时的 y 坐标(相对于素材左上顶点), 单位为逻辑像素（dp）"),
    DP_UP_X("__DP_UP_X__", MacroEnum.UP_X, "手指离开手机屏幕时的 x 坐标(相对于素材左上顶点),单位为逻辑像素（dp）"),
    DP_UP_Y("__DP_UP_Y__", MacroEnum.UP_Y, "手指离开手机屏幕时的 y 坐标(相对于素材左上顶点),单位为逻辑像素（dp）"),
    ;


    private final String key;
    private final String desc;
    private final MacroEnum contact;

    JuGaoMacroTypeEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (JuGaoMacroTypeEnum value : JuGaoMacroTypeEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }
}
