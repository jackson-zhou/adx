package com.dezhong.adx.rtb.controller.fanwei.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/7 12:11.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FanWeiImageRes {
    /**
     * 图片素材url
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
}
