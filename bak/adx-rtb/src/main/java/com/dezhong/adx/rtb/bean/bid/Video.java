package com.dezhong.adx.rtb.bean.bid;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by cjf on 2021/04/04.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Video {
    // @formatter:off
    /** 播放器宽（广告位尺寸）  */
    private Integer w;
    /** 播放器高（广告位尺寸）  */
    private Integer h;
    /** 视频最短时长（单位：秒）*/
    private Integer minduration;
    /** 视频最长时长（单位：秒） */
    private Integer maxduration;
    /** 支持的内容mime-type， 常用的类型包括用于windows媒体的video/x-ms-wmv以及用于Flash视频的video/x-flv. */
    private List<String> mimes;
    // @formatter:on
}
