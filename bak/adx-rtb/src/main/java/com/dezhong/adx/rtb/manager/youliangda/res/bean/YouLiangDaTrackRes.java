package com.dezhong.adx.rtb.manager.youliangda.res.bean;

import lombok.Data;

import java.util.List;

@Data
public class YouLiangDaTrackRes {
    /**
     * 事件类型
     */
    private String trackType;
    /**
     * 上报URL列表，需要进⾏宏替换后再上报
     */
    private List<String> urls;
}
