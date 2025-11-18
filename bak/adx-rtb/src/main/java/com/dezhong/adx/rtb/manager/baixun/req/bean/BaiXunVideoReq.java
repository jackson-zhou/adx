package com.dezhong.adx.rtb.manager.baixun.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BaiXunVideoReq {
    /**
     * 视 频 格 式 , 多 个 以 逗 号 分 割 ， 如 ：
     * video/mp4,video/3gpp
     */
    private String mimes;
    /**
     * 最小播放时长，单位秒
     */
    private Integer minduration;
    /**
     * 最大播放时长，单位秒
     */
    private Integer maxduration;
    /**
     * 播放器宽
     */
    private Integer w;
    /**
     * 播放器高
     */
    private Integer h;
    /**
     * 是否允许跳过
     */
    private Integer skip;
    /**
     * 几秒后允许跳过
     */
    private Integer skipafter;
    /**
     * 视频类型, 0 普通视频 1 激励视频
     */
    private Integer videotype;
}
