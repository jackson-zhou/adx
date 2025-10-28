package com.dezhong.adx.rtb.manager.hongtudongli.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2022/11/22 17:30.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HongTuDongLiVideoReq {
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
}
