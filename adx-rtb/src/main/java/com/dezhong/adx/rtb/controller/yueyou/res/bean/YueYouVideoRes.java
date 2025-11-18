package com.dezhong.adx.rtb.controller.yueyou.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/10/25 17:28.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YueYouVideoRes {
    /**
     * 视频地址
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
     * 素材时长,秒
     */
    private Integer duration;
    /**
     * 视频封面地址
     */
    private String cover_url;
    /**
     * 视频结束封面地址
     */
    private String end_image;
}
