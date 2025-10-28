package com.dezhong.adx.rtb.manager.youxuan.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl Create on 2022/10/07 14:19
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouXuanVideoReq {
    /**
     * 广告位宽度
     */
    private Integer w;
    /**
     * 广告位高度,保持原始渲染位置的高宽比
     */
    private Integer h;
    /**
     * 视频类型 1：原生视频 2：激励视频
     */
    private Integer type;
    /**
     * 视频最短时长，单位：秒
     */
    private Integer minduration;
    /**
     * 视频最大时长，单位：秒
     */
    private Integer maxduration;
    /**
     * 视频广告开始播放的延时时间：
     *
     * 0: 前贴 1: 中贴 2: 后贴
     */
    private Integer startdelay;
    /**
     * 支持的视频类型，如 video/mp4
     */
    private List<String> mimes;
    /**
     * 视频播放方式：0：不限；1：横屏；2：竖屏
     */
    private Integer orientation;
    /**
     * 视频加载方式：0：不限；1：实时；2：预加载
     */
    private Integer delivery;
    /**
     * 指示视频广告在视频流中的播放位置1： Linear/in-Stream，在视频流中展现2：Non- Linear/Overlay，悬浮在视频内容上展现
     */
    private Integer linearity;
    /**
     * 最小比特率，单位：Kbps
     */
    private Integer minbitrate;
    /**
     * 最大比特率，单位：Kbps
     */
    private Integer maxbitrate;
}
