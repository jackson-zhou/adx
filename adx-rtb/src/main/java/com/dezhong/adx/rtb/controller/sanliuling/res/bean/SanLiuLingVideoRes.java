package com.dezhong.adx.rtb.controller.sanliuling.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl
 * @date 2022/3/23 10:32
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SanLiuLingVideoRes {
    /**
     * 视频的播放时长，以毫秒为单位
     */
    private Integer duration;
    /**
     * 视频支持格式, 1：video/mp4, mp4 格式；2：video/3gpp, 3gp 格式； 3：video/x-msvideo, avi 格式；4：video/x-flv, flv 格式；5：video/x- ms-wmv,
     * wmv 格式；6：video/quicktime, mov 格式。
     */
    private Integer mimeType;
    /**
     * 视频文件宽度
     */
    private Integer width;
    /**
     * 视频文件高度
     */
    private Integer height;
    /**
     * 视频文件的 url，流视频文件为转码以后的地址
     * 当视频类型 vidtoType 为 3 时地址为 VAST 代码，为 4 时为 HTML 代码
     */
    private String videoUrl;
    /**
     * 视频文件的封面图片 url
     */
    private String coverUrl;
    /**
     * 视频大小，以 KB 为单位
     */
    private Integer length;
    /**
     * 视频播放事件监测信息
     */
    private List<SanLiuLingEventTrackRes> eventTracks;
    /**
     * 视频类型，1：原生视频；2：激励视频；3：VAST，4：HTML
     */
    private Integer videoType;
    /**
     * 在播放时间到达最小播放时长后是否允许出现跳过按钮，1：允许跳过；0：不允许跳过
     */
    private Integer skip;
    /**
     * 视频允许跳过最小播放时长，以毫秒为单位，当
     * skip=1 时有效
     */
    private Integer skipMinTime;
    /**
     * 激励视频预加载后的有效时间（在该时间间隔内播放有效），以毫秒为单位
     */
    private Integer preloadTtl;
    /**
     * 视频播放完后需要展示的 endcard 图片地址
     */
    private String endcardUrl;
    /**
     * 视屏的背景图片
     */
    private String backgroundUrl;
    /**
     * 视屏描述
     */
    private String videoDesc;
    /**
     * 视频点击跳转地址，如果是 html 代码，需要使用 webview 对其渲染
     */
    private String c_url;
    /**
     * 视频播放完成后的文案 4 字
     */
    private String lastFrameText;
    /**
     * 视频播放完成后的 icon 地址
     */
    private String lastFrameIconUrl;
    /**
     * 视屏广告 icon 地址
     */
    private String iconUrl;
    /**
     * 视频广告 icon 描述或行动语
     */
    private String iconDesc;
    /**
     * 缓存激励视频后多长时间内播放算为有效，以秒为单位
     */
    private Integer validTime;
}
