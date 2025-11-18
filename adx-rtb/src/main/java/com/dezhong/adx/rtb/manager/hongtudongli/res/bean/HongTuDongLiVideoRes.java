package com.dezhong.adx.rtb.manager.hongtudongli.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2022/11/22 18:12.
 */
@Data
public class HongTuDongLiVideoRes {
    /**
     * 视频物料的宽度，像素
     */
    private Integer w;
    /**
     * 视频物料的高度，像素
     */
    private Integer h;
    /**
     * 1: 原生视频 2：激励视频
     */
    private Integer type;
    /**
     * 视频大小，kb
     */
    private Integer size;
    /**
     * 视频类型 video/mp4
     */
    private List<String> mimes;
    /**
     * 视频物料地址
     */
    private String url;
    /**
     * 时长，秒
     */
    private Integer duration;
    /**
     * 封面
     */
    private String cover;
    /**
     * 是否允许跳过，0：不允许，1：允许
     */
    private Integer skip;
    /**
     * 强制播放时长
     */
    private Integer skip_min_time;
    /**
     * 最长缓存时间，激励视频有效
     */
    private Integer pre_load_ttl;
    /**
     * 视频尾帧信息，激励视频有效
     */
    private HongTuDongLiCardRes card;
}
