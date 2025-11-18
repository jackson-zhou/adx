package com.dezhong.adx.rtb.manager.ltmb.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2024/4/2 10:43.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LtmbVideoReq {
    /**
     * 播放器宽（广告位尺寸）
     */
    private Integer w;
    /**
     * 播放器高（广告位尺寸）
     */
    private Integer h;
    /**
     * 视频最短时长（单位： 秒）
     */
    private Integer minduration;
    /**
     * 视频最长时长（单位： 秒）
     */
    private Integer maxduration;
    /**
     * 支持的内容 mime-type， 常用的类型包括用于 windows 媒体的 video/x-ms-wmv 以及用于 Flash 视频的
     * video/x- flv.
     */
    private List<String> mimes;
}
