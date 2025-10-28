package com.dezhong.adx.rtb.controller.dongqiudi.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DongQiuDiBannerResBean {

    /** 图片宽度	图片物料的宽度，单位: 像素，如果同时包含视频信息，则该字段也同样代表视频的宽度 */
    private Integer w;
    /** 图片高度	图片物料的高度，单位: 像素，如果同时包含视频信息，则该字段也同样代表视频的高度 */
    private Integer h;
    /** 图片地址	图片物料网络访问地址 */
    private String url;
    /** 图片类型	image/gif image/jpeg image/jpg image/png */
    private String mimes;
    /** 是否允许跳过	默认值：0：不允许，1：允许 */
    private Integer skip;
    /** 播放时长	当样式为视频开屏样式时，该字段有效 */
    private Integer duration;
    /** 视频地址	当存在该字段时，代表该位置为是视频物料 */
    private String videoUrl;
    /** 强制播放时间	在播放或者展示超过指定的时间后，在 skip=1 的前提下允许跳过 */
    private Integer skipMinTime;
}
