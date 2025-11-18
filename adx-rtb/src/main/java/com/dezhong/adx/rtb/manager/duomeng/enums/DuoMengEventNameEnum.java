package com.dezhong.adx.rtb.manager.duomeng.enums;

import lombok.Getter;

/**
 * @author Szl
 * @date 2022/3/7 10:01
 */
@Getter
public enum DuoMengEventNameEnum {
    VIDEO_START("VIDEO_START", "视频开始播放"),
    VIDEO_END("VIDEO_END", "视频播放结束"),
    DOWN_START("DOWN_START", "应用开始下载"),
    DOWN_END("DOWN_END", "应用开始完成"),
    INSTALL_END("INSTALL_END", "应用安装完成"),
    VIDEO_HALF("VIDEO_HALF", "播放百分之五十")
    ;

    private final String key;
    private final String desc;

    DuoMengEventNameEnum(String key, String desc){
        this.key = key;
        this.desc = desc;
    }

    public static String match(Integer type) {
        switch (type){
            case 1:
                return VIDEO_START.getKey();
            case 3:
                return VIDEO_END.getKey();
            case 4:
                return DOWN_START.getKey();
            case 5:
                return DOWN_END.getKey();
            case 6:
                return INSTALL_END.getKey();
            case 7:
                return VIDEO_HALF.getKey();
        }
        return null;
    }
}
