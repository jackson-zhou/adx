package com.dezhong.adx.rtb.manager.sanliuling.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Video Object - 视频相关对象详述
 * ▼ 2.9.1 Video Object详述
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SanliulingVideoObjectReq {
    
    /**
     * 广告视频素材宽度
     * 类型：int
     * 必填：N
     */
    private Integer w;
    
    /**
     * 广告视频素材高度
     * 类型：int
     * 必填：N
     */
    private Integer h;
    
    /**
     * 广告视频最短播放时长
     * 类型：int
     * 必填：N
     * 描述：单位是秒
     */
    private Integer minduration;
    
    /**
     * 广告视频最长播放时长
     * 类型：int
     * 必填：N
     * 描述：单位是秒
     */
    private Integer maxduration;
    
    /**
     * 视频广告的格式
     * 类型：int
     * 必填：N
     * 描述：0-ANY,任意格式; 1-FLV,flv格式; 2-MP4,mp4格式
     */
    private Integer format;
}