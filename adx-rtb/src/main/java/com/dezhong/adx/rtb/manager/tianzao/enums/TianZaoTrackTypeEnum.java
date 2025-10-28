package com.dezhong.adx.rtb.manager.tianzao.enums;

import lombok.Getter;

@Getter
public enum TianZaoTrackTypeEnum {

    IMP(1,"曝光监测"),
    CLICK(2,"点击监测"),
    DOWN_START(3,"下载开始监测"),
    DOWN_END(4,"下载完成监测"),
    INSTALL_START(5,"安装开始监测"),
    INSTALL_END(6,"安装完成监测"),
    CLOSE(8,"广告被关闭"),
    DP_FAIL(16,"deeplink 打开失败监测"),
    DP_SUCC(17,"deeplink 打开成功监测"),
    VIDEO_START(31,"视频开始播放"),
    VIDEO_ONE_QUARTER(32,"视频开始播放至 25%"),
    VIDEO_HALF(33,"视频开始播放至 50%"),
    VIDEO_THREE_QUARTER(34,"视频开始播放至 75%"),
    VIDEO_END(35,"视频播放结束"),
    VIDEO_SKIP(36,"视频跳过"),
    VIDEO_FULL(37,"视频全屏播放"),
    VIDEO_UNFULL(38,"视频退出全屏播放"),
    VIDEO_LOAD_SUCCESS(39,"视频加载成功监测"),
    VIDEO_LOAD_FAIL(40,"视频加载失败监测"),
    VIDEO_MUTE(41,"视频静音监测"),
    VIDEO_UNMUTE(42,"视频取消静音监测"),
    VIDEO_PAUSE(43,"视频暂停播放监测"),
    VIDEO_REPLAY(44,"视频继续播放监测"),
    VIDEO_CLOSE(49,"视频关闭事件监测"),
    VIDEO_CLICK(50,"视频点击事件监测");
    private final Integer type;
    private final String desc;

    TianZaoTrackTypeEnum(Integer type, String desc) {
        this.type = type;
        this.desc = desc;
    }



}
