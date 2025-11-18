package com.dezhong.adx.rtb.manager.senle.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

@Getter
public enum SenLeMacroEnum {
    WIDTH("_WIDTH_",MacroEnum.WIDTH,"选填	实际展示在手机屏幕上广告位的宽度"),
    HEIGHT("_HEIGHT_",MacroEnum.HEIGHT,"选填	实际展示在手机屏幕上广告位的高度"),
    PNT_DOWN_X("_ABS_DOWN_X_",MacroEnum.PNT_DOWN_X,"选填	相对与屏幕的(0,0)点坐标的点击位置(x,y); 代表点击触发 x 坐标的实际值"),
    PNT_DOWN_Y("_ABS_DOWN_Y_",MacroEnum.PNT_DOWN_Y,"选填	相对与屏幕的(0,0)点坐标的点击位置(x,y); 代表点击触发 y坐标的实际值"),
    PNT_UP_X("_ABS_UP_X_",MacroEnum.PNT_UP_X,"选填	相对与屏幕的(0,0)点坐标的点击位置(x,y); 代表点击结束 x 坐标的实际值"),
    PNT_UP_Y("_ABS_UP_Y_",MacroEnum.PNT_UP_Y,"选填	相对与屏幕的(0,0)点坐标的点击位置(x,y); 代表点击结束 y 坐标的实际值"),
    TS_S("_TS_S_",MacroEnum.TS_S,"选填	当前时间戳秒数,单位秒"),
    START_TS("_START_TS_",null,"选填	事件触发的时间戳(并不特指点击上报)，单位毫秒,例如：曝光上报，为当前时间戳，落地页与点击上报，为用户点击广告按下屏幕的时刻。"),
    END_TS("_END_TS_",null,"选填	事件结束的时间戳，单位毫秒，例如：落地页与点击上报，为用户点击广告离开屏幕的时刻。"),
    CLICK_ID("_CLICK_ID_",null,"选填	值来源于 adct=4 时请求curl 获取到的响应内容，用于追踪转化效果"),
    DOWN_X("_RLT_DOWN_X_",MacroEnum.DOWN_X,"选填	相对与广告位左上角的点击位置(x,y); 代表点击触发 x 坐标的实际值"),
    DOWN_Y("_RLT_DOWN_Y_",MacroEnum.DOWN_Y,"选填	相对与广告位左上角的点击位置(x,y); 代表点击触发 y 坐标的实际值"),
    UP_X("_RLT_UP_X_",MacroEnum.UP_X,"选填	相对与广告位左上角的点击位置(x,y); 代表点击结束 x 坐标的实际值"),
    UP_Y("_RLT_UP_Y_",MacroEnum.UP_Y,"选填	相对与广告位左上角的点击位置(x,y); 代表点击结束 y 坐标的实际值"),
    // todo
    DP_WIDTH("_DP_WIDTH_",null,"选填	广告位的宽度，Android 端单位为逻辑像素 （dp）"),
    DP_HEIGHT("_DP_HEIGHT_",null,"选填	广告位的高度，Android 端单位为逻辑像素 （dp）"),
    DP_DOWN_X("_DP_DOWN_X_",null,"选填	手指按下时的 x 坐标(相对于素材左上顶点), Android 端单位为逻辑像素（dp）"),
    DP_DOWN_Y("_DP_DOWN_Y_",null,"选填	手指按下时的 y 坐标(相对于素材左上顶点), Android 端单位为逻辑像素（dp）"),
    DP_UP_X("_DP_UP_X_",null,"选填	手指离开手机屏幕时的 x 坐标(相对于素材左上 顶点), Android 端单位为逻辑像素（dp）"),
    DP_UP_Y("_DP_UP_Y_",null,"选填	手指离开手机屏幕时的 y 坐标(相对于素材左上 顶点), Android 端单位为逻辑像素（dp）")
    ;
    private final String key;
    private final String desc;
    private final MacroEnum contact;

    SenLeMacroEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (SenLeMacroEnum value : SenLeMacroEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }
}
