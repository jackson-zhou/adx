package com.dezhong.adx.rtb.manager.meiyue.res.bean;

import lombok.Data;

/**
 * @author by szl on 2023/3/24 12:02.
 */
@Data
public class MeiYueBannerRes {
    /**
     * 素材类型，1:图片	2:视频
     */
    private Integer type;
    /**
     * 物料的宽度
     */
    private Integer w;
    /**
     * 物料的高度
     */
    private Integer h;
    /**
     * 图片 url, 图片广告时存在
     */
    private String img;
    /**
     * 图片格式， image/gif， image/jpeg， image/jpg ，image/png
     */
    private String mimes;
    /**
     * video url 开屏视频广告时必填
     */
    private String video;
    /**
     * 当样式为视频开屏样式时，该字段有效
     */
    private Integer duration;
    /**
     * 开屏视频广告是否允许跳过，默认值：0：不允许，1：允许
     */
    private Integer skip;
}
