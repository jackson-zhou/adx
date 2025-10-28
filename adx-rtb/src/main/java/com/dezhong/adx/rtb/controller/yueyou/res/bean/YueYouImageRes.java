package com.dezhong.adx.rtb.controller.yueyou.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/10/25 17:29.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YueYouImageRes {
    /**
     * 图片地址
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
