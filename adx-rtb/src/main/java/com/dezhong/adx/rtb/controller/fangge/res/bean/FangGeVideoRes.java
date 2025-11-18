package com.dezhong.adx.rtb.controller.fangge.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2024/3/13 18:10.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FangGeVideoRes {
    /**
     * 视频url
     */
    private String url;
    /**
     * 素材宽
     */
    private Integer w;
    /**
     * 素材⾼
     */
    private Integer h;
    /**
     * 视频时⻓，单位秒
     */
    private Integer duration;
    /**
     * 封⾯图
     */
    private String cover_url;
}
