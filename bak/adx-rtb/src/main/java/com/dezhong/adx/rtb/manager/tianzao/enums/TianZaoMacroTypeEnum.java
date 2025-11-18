package com.dezhong.adx.rtb.manager.tianzao.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

@Getter
public enum TianZaoMacroTypeEnum {
    DOWN_X("__DOWN_X__",MacroEnum.DOWN_X,"用户手指按下时的横坐标,如无法获取时，请填”-999(相对素材的坐标)"),
    DOWN_Y("__DOWN_Y__",MacroEnum.DOWN_Y,"用户手指按下时的纵坐标,如无法获取时，请填”-999” (相对素材的坐标)"),
    UP_X("__UP_X__",MacroEnum.UP_X,"用户手指离开手机屏幕时的横坐标,如无法获取时，请填”-999” (相对素材的坐标)"),
    UP_Y("__UP_Y__",MacroEnum.UP_Y,"用户手指离开手机屏幕时的纵坐标,如无法获取时，请填”-999”(相对素材的坐标)"),
    ADOWN_X("__ADOWN_X__",MacroEnum.PNT_DOWN_X,"用户手指按下时的横坐标,如无法获取时，请填”-999”(绝对坐标)"),
    ADOWN_Y("__ADOWN_Y__",MacroEnum.PNT_DOWN_Y,"用户手指按下时的纵坐标,如无法获取时，请填”-999” (绝对坐标)"),
    AUP_X("__AUP_X__",MacroEnum.PNT_UP_X,"用户手指离开手机屏幕时的横坐标,如无法获取时，请填”-999” (绝对坐标)"),
    AUP_Y("__AUP_Y__",MacroEnum.PNT_UP_Y,"用户手指离开手机屏幕时的纵坐标,如无法获取时，请填”-999”(绝对坐标)"),
    CLICK_ID("__CLICK_ID__",null,"把 data 数据获取到的 clickid，进行宏替换，详见 CLICK_ID1"),
    TIME_START("__TIME_START__",MacroEnum.TS,"事件触发的时间戳，单位毫秒，例如：落地页与点击上报，为用户点击广告按下屏幕的时间"),
    TIME_END("__TIME_END__",null,"事件结束的时间戳，单位毫秒，例如：落地页与点击上报，为用户点击广告离开屏幕的时间"),
    TIME_START_SE("__TIME_START_SE__",null,"当前事件发生时的时间戳（秒，10 位）"),
    IP("__IP__",null,"上报地址IP，需要和设备请求时的IP一致，否则会出现IP飘移问题。"),
    WIDTH("__WIDTH__",MacroEnum.WIDTH,"广告位实际宽度（无法获取填请求时宽度或 0）"),
    HEIGHT("__HEIGHT__",MacroEnum.HEIGHT,"广告位实际高度（无法获取填请求时高度或 0）"),
    LONGITUDE("__LONGITUDE__",MacroEnum.LONGITUDE,"地理位置信息：经度"),
    LATITUDE("__LATITUDE__",MacroEnum.LATITUDE,"地理位置信息：纬度"),
    USERAGENT("__USERAGENT__",null,"User-agent 需要和请求时的UA一致"),
    VIDEO_TIME("__VIDEO_TIME__",null,"视频总时长，单位秒"),
    VIDEO_BEHAVIOR("__VIDEO_BEHAVIOR__",null,"播放方式, 0:自动播放 1: 手动播放"),
    VIDEOPLAY_CUR("__VIDEOPLAY_CUR__",MacroEnum.PROGRESS,"当前播放进度，单位秒"),
    VIDEO_START_TIME("__VIDEO_START_TIME__",null,"视频播放开始时间，单位为秒。如果视频从头开始播放，则为 0"),
    VIDEO_END_TIME("__VIDEO_END_TIME__",null,"视频播放结束时间，单位为秒。如果视频播放到结尾，则等于视频总时长"),
    VIDEO_PLAY_FIRSR_FRAME("__VIDEO_PLAY_FIRSR_FRAME__",null,"视频是否从第一帧开始播放。从第一帧开始播放，则为 1；否则，为 0"),
    VIDEO_PLAY_LAST_FRAME("__VIDEO_PLAY_LAST_FRAME__",null,"视频是否播放到最后一帧。播放到最后一帧，则为1；否则，为 0"),
    VIDEO_SCENE("__VIDEO_SCENE__",null,"播放场景 1: 在广告曝光区域播放；2: 全屏竖屏， 只展示视频；3: 全屏竖屏、屏幕上方展示视频，下方展示广告推广目标；4: 全屏横屏，只展示视频；0: 其他开发者自定义场景"),
    VIDEO_PLAY_TYPE("__VIDEO_PLAY_TYPE__",null,"播放类型1: 第一次播放2: 暂停后继续播放3: 重新开始播放"),
    VIDEO_STATUS("__VIDEO_STATUS__",null,"播放状态0: 正常播放1: 视频加载中2: 播放错误"),
    ;
    private final String key;
    private final String desc;
    private final MacroEnum contact;

    TianZaoMacroTypeEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (TianZaoMacroTypeEnum value : TianZaoMacroTypeEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }
}
