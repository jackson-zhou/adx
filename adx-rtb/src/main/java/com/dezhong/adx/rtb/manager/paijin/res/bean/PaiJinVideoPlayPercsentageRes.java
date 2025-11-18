package com.dezhong.adx.rtb.manager.paijin.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/10/13 17:05.
 */
@Data
public class PaiJinVideoPlayPercsentageRes {
    /**
     * 播放进度，0.25 表示 25%
     */
    private Float checkPoint;
    /**
     * 上报地址
     */
    private List<String> urls;
}
