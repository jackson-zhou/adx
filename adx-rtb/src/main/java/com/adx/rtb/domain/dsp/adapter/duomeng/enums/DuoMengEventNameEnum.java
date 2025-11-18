package com.adx.rtb.domain.dsp.adapter.duomeng.enums;

import lombok.Getter;

/**
 * 多盟事件名称枚举
 */
@Getter
public enum DuoMengEventNameEnum {
    VIDEO_START("VIDEO_START", "视频开始播放"),
    VIDEO_END("VIDEO_END", "视频播放结束"),
    DOWN_START("DOWN_START", "应用开始下载"),
    DOWN_END("DOWN_END", "应用下载完成"),
    INSTALL_END("INSTALL_END", "应用安装完成"),
    VIDEO_HALF("VIDEO_HALF", "播放百分之五十");

    private final String key;
    private final String desc;

    DuoMengEventNameEnum(String key, String desc) {
        this.key = key;
        this.desc = desc;
    }

    public static String match(Integer type) {
        if (type == null) {
            return null;
        }
        return switch (type) {
            case 1 -> VIDEO_START.getKey();
            case 3 -> VIDEO_END.getKey();
            case 4 -> DOWN_START.getKey();
            case 5 -> DOWN_END.getKey();
            case 6 -> INSTALL_END.getKey();
            case 7 -> VIDEO_HALF.getKey();
            default -> null;
        };
    }
}

