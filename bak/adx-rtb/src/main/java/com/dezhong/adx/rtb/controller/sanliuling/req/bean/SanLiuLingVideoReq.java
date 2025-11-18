package com.dezhong.adx.rtb.controller.sanliuling.req.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/3/22 20:50
 */
@Data
public class SanLiuLingVideoReq {
    /**
     * 最小的视频长度，闭区间，包含最小长度， 以毫秒为单位，默认为 0 不限制
     */
    private Integer minDuration;
    /**
     * 最大的视频长度，闭区间，包含最大长度， 以毫秒为单位，默认为 0 不限制
     */
    private Integer maxDuration;
    /**
     * 支持的视频类型, video/mp4, mp4 格式； video/3gpp, 3gp 格式；
     * video/x-msvideo, avi 格式； video/x-flv, flv 格式； video/x-ms-
     * wmv,wmv 格式； video/quicktime, mov 格式。默认为空不限制，
     */
    private List<String> mimeTypes;
    /**
     * 允许的视频尺寸，仅对原生视频广告适用，对于激励视频广告，该字段将不起作用
     */
    private List<SanLiuLingSizeReq> sizes;
    /**
     * 允许的视频最大长度，以 KB 为单位，默认为 0 不限制
     */
    private Integer maxLength;
    /**
     * 请求视频类型，1：原生视频；2：激励视频；
     */
    private Integer videoType;
    /**
     * 视频的加载方式，0：不限；1：实时；2：预加载
     */
    private Integer delivery;
    /**
     * 视频播放形式，1：竖屏，2：横屏。激励视频必填
     */
    private Integer orientation;
}
