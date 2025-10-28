package com.dezhong.adx.rtb.manager.meiyue.res.bean;

import lombok.Data;

/**
 * @author by szl on 2023/3/24 11:50.
 */
@Data
public class MeiYueVideoRes {
    /**
     * 物料的宽度
     */
    private Integer w;
    /**
     * 物料的高度
     */
    private Integer h;
    /**
     * 视频大小，单位：KB
     */
    private Integer size;
    /**
     * 视频格式，video/mp4
     */
    private String mimes;
    /**
     * Video url
     */
    private String url;
    /**
     * 视频长度，单位：秒
     */
    private Integer duration;
    /**
     * 视频物料的封面图信息
     */
    private MeiYueImageRes cover;
    /**
     * 是否允许跳过：0 :不允许， 1 :允许
     */
    private Integer skip;
    /**
     * 强制播放时长，单位: 秒
     */
    private Integer minPlayTime;
}
