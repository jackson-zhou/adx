package com.dezhong.adx.rtb.controller.hupu.req.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2022/01/11.
 */
@Data
public class HuPuVideoBeanReq {
    /** 视频广告最短播放时长，单位是秒 */
    private Integer minduration;
    /** 视频广告最长播放时长，单位是秒 */
    private Integer maxduration;
    /** 广告素材类型mime类型限制 */
    private List<String> mimes;
    /** 视频广告宽度 */
    private Integer w;
    /** 视频广告长度 */
    private Integer h;
}
