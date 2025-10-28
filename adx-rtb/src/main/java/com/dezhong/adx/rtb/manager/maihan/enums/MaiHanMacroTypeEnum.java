package com.dezhong.adx.rtb.manager.maihan.enums;

import com.dezhong.adx.rtb.constant.enums.MacroEnum;
import lombok.Getter;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author by wenfang.shen on 2022/10/25
 */
@Getter
public enum MaiHanMacroTypeEnum {
    WIDTH("__WIDTH__", MacroEnum.WIDTH, "实际广告位的宽，单位：像素"),
    HEIGHT("__HEIGHT__", MacroEnum.HEIGHT, "实际广告位的高，单位：像素"),
    PNT_DOWN_X("__DOWN_X__", MacroEnum.PNT_DOWN_X, "用户手指按下时的横坐标，无法获取时，需替换为-999"),
    PNT_DOWN_Y("__DOWN_Y__", MacroEnum.PNT_DOWN_Y, "用户手指按下时的纵坐标，无法获取时，需替换为-999"),
    PNT_UP_X("__UP_X__", MacroEnum.PNT_UP_X, "用户手指离开设备屏幕时的横坐标，无法获取时，需替换为-999"),
    PNT_UP_Y("__UP_Y__", MacroEnum.PNT_UP_Y, "用户手指离开设备屏幕时的纵坐标，无法获取时，需替换为-999"),
    ACTION_ID("__ACTION_ID__", null, "转化行为类型 5：开始下载 6：安装完成 7：下载完成"),
    CLICK_ID("__CLICK_ID__", null, "广点通平台下载类广告点击上报响应的clickid字段"),
    EVENT_TIME_START("__EVENT_TIME_START__", null, "替换事件开始触发的时间戳（单位：毫秒13位整形）例如，点击追踪，为用户点击广告按下那一刻的时间戳(单位：毫秒13位整形)"),
    EVENT_TIME_END("__EVENT_TIME_END__", null, "替换事件结束触发的时间戳（单位：毫秒13位整形）例如，点击追踪，为用户点击广告抬起那一刻的时间戳(单位：毫秒13位整形)，其中，展示监测的__EVENT_TIME_START__和__EVENT_TIME_END__可以相同"),
    DOWN_X("__OFFSET_X__", MacroEnum.DOWN_X, "X轴宏(Click Position X) 替换为以广告左上角为原点的点击位置横坐标(单位：像素，且为正整数)"),
    DOWN_Y("__OFFSET_Y__", MacroEnum.DOWN_Y, "Y轴宏(Click Position Y) 替换为以广告左上角为原点的点击位置纵坐标(单位：像素，且为正整数)"),
    TS("__LOCAL_TIMESTAMP__", MacroEnum.TS, "应用本地时间戳，毫秒值"),
    VIDEO_TIME("__VIDEO_TIME__", null, "视频总时长，单位：秒"),
    BEGIN_TIME("__BEGIN_TIME__", null, "视频播放开始时间，单位：秒。如果视频从头开始播放，则为0"),
    END_TIM("__END_TIME__", null, "视频播放开始时间，单位：秒。如果视频播放到结尾，则等于视频总时长"),
    PLAY_FIRST_FRAME("__PLAY_FIRST_FRAME__", null, "视频是否从第一帧开始播放。从第一帧开始播放，则为1，否则为0"),
    PLAY_LAST_FRAME("__PLAY_LAST_FRAME__", null, "视频是否播放到最后一帧。播放到最后一帧为1，否则为0"),
    SCENE("__SCENE__", null, "视频播放场景，推荐场景如下 1：在广告曝光区域播放 2：全屏竖屏、只展示视频 3：全屏竖屏、屏幕上方展示视频、下方展示广告推广目标网页 4：全屏横屏、只展示视频 0：其他开发者自定义场景"),
    TYPE("__TYPE__", null, "播放类型 1：第一次播放 2：暂停后继续播放 3：重新开始播放"),
    BEHAVIOR("__BEHAVIOR__", null, "播放行为 1：自动播放 2：点击播放"),
    STATUS("__STATUS__", null, "播放状态 0：正常播放 1：视频加载中 2：播放错误"),
    PROGRESS("__PROGRESS__", MacroEnum.PROGRESS, "触发该事件时的广告播放进度，单位：秒");
    private final String key;
    private final String desc;
    private final MacroEnum contact;

    MaiHanMacroTypeEnum(String key, MacroEnum contact, String desc) {
        this.key = key;
        this.desc = desc;
        this.contact = contact;
    }

    public static Map<String, MacroEnum> mappingResult() {
        Map<String, MacroEnum> data = new LinkedHashMap<>();
        for (MaiHanMacroTypeEnum value : MaiHanMacroTypeEnum.values()) {
            data.put(value.key, value.contact);
        }
        return data;
    }
}
