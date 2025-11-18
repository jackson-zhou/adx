package com.dezhong.adx.rtb.manager.baixun.res.bean;

import lombok.Data;

import java.util.List;

@Data
public class BaiXunProgressTrackRes {
    /**
     * 播放到多少秒，0 表示开始播放监测，-1 表示完成播放监测
     */
    private Integer pos;
    /**
     * 监测上报地址
     */
    private List<String> tracks;
}
