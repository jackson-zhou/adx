package com.dezhong.adx.rtb.constant.enums;

import com.alibaba.fastjson.annotation.JSONCreator;
import com.alibaba.fastjson.annotation.JSONField;

/**
 * 上报事件
 *
 * @author by cjf on 2021/04/06.
 */
public enum EventTypeEnum {
    WIN("WIN", "竞价胜出"),
    IMP("IMP", "广告曝光"),
    CLICK("CLICK", "广告点击"),
    CLOSE("CLOSE", "广告关闭"),
    DP_START("DP_START", "deeplink 开始调起(废弃不使用)"),
    DP_SUCC("DP_SUCC", "deeplink 调起成功"),
    DP_FAIL("DP_FAIL", "deeplink 调起失败"),
    DOWN_START("DOWN_START", "应用开始下载"),
    DOWN_END("DOWN_END", "应用开始完成"),
    INSTALL_START("INSTALL_START", "应用开始安装"),
    INSTALL_END("INSTALL_END", "应用安装完成"),
    VIDEO_START("VIDEO_START", "视频开始播放"),
    VIDEO_END("VIDEO_END", "视频播放结束"),
    VIDEO_CLICK("VIDEO_CLICK", "视频点击"),
    VIDEO_CLOSE("VIDEO_CLOSE", "视频关闭"),
    VIDEO_SKIP("VIDEO_SKIP", "视频跳过播放"),
    VIDEO_MUTE("VIDEO_MUTE", "视频静音播放"),
    VIDEO_UNMUTE("VIDEO_UNMUTE", "视频取消静音播放"),
    VIDEO_PAUSE("VIDEO_PAUSE", "视频暂停播放"),
    VIDEO_REPLAY("VIDEO_REPLAY", "视频取消暂停继续播放"),
    VIDEO_FULL("VIDEO_FULL", "视频全屏播放"),
    VIDEO_UNFULL("VIDEO_UNFULL", "视频退出全屏播放"),
    VIDEO_LOAD_SUCCESS("VIDEO_LOAD_SUCCESS", "视频加载成功"),
    VIDEO_LOAD_FAIL("VIDEO_LOAD_FAIL", "视频加载失败"),
    VIDEO_ONE_QUARTER("VIDEO_ONE_QUARTER", "视频播放 1/4"),
    VIDEO_HALF("VIDEO_HALF", "视频播放 1/2"),
    VIDEO_THREE_QUARTER("VIDEO_THREE_QUARTER", "视频播放 3/4"),
    ;

    private final String key;
    private final String desc;

    EventTypeEnum(String key, String desc) {
        this.key = key;
        this.desc = desc;
    }

    @JSONField
    public String getKey() {
        return key;
    }

    @JSONCreator
    public static EventTypeEnum getEventTypeEnum(String event) {
        for (EventTypeEnum value : EventTypeEnum.values()) {
            if (value.key.equals(event)) {
                return value;
            }
        }
        return null;
    }
}
