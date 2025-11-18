package com.dezhong.adx.rtb.manager.senle.enums;

import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import lombok.Getter;

@Getter
public enum SenLeEventTypeEnum {
    //视频跟踪事件类型，1: 开始播放; 2:播放至 25%时; 3:播放至 50% 时; 4:播放至 75%时; 5:播放完成 6:视频静音; 7:视频全屏; 8:视频跳过;9:视频关闭
    VIDEO_START(1, "视频开始播放"),
    VIDEO_ONE_QUARTER(2, "视频播放 1/4"),
    VIDEO_HALF(3, "视频播放 1/2"),
    VIDEO_THREE_QUARTER(4, "视频播放 3/4"),
    VIDEO_END(5, "视频播放结束"),
    VIDEO_MUTE(6, "视频静音播放"),
    VIDEO_FULL(7, "视频全屏播放"),
    VIDEO_SKIP(8, "视频跳过播放"),
    VIDEO_CLOSE(9, "视频关闭"),
    ;
    private final Integer key;
    private final String desc;

    SenLeEventTypeEnum(Integer key, String desc) {
        this.key = key;
        this.desc = desc;
    }


    public static EventTypeEnum match(Integer ttype) {
        switch (ttype) {
            case 2:
                return EventTypeEnum.VIDEO_ONE_QUARTER;
            case 3:
                return EventTypeEnum.VIDEO_HALF;
            case 4:
                return EventTypeEnum.VIDEO_THREE_QUARTER;
            case 5:
                return EventTypeEnum.VIDEO_END;
            case 6:
                return EventTypeEnum.VIDEO_MUTE;
            case 7:
                return EventTypeEnum.VIDEO_FULL;
            case 8:
                return EventTypeEnum.VIDEO_SKIP;
            case 9:
                return EventTypeEnum.VIDEO_CLOSE;
            case 1:
            default:
                return EventTypeEnum.VIDEO_START;
        }
    }

}
