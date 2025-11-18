package com.dezhong.adx.rtb.controller.fanwei.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/7 12:10.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FanWeiVideoRes {
    /**
     * 视频url
     */
    private String url;
    /**
     * 素材宽
     */
    private Integer w;
    /**
     * 素材高
     */
    private Integer h;
    /**
     * 视频时长，单位秒
     */
    private Integer duration;
}
