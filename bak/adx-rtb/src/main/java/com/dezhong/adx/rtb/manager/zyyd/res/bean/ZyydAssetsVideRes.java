package com.dezhong.adx.rtb.manager.zyyd.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/06/18.
 */
@Data
public class ZyydAssetsVideRes {
    /** 视频url */
    private String video_url;
    /** 封面图url */
    private String cover_url;
    /** 广告时长，单位为秒 */
    private Integer duration;
    /** 封面图片宽度， 单位象素 */
    private Integer cover_width;
    /** 封面图片高度， 单位象素 */
    private Integer cover_height;
    /** 视频播放相关监控 */
    private List<ZyydEventImpRes> event_imp;
}
