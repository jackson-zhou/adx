package com.dezhong.adx.rtb.manager.baixun.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BaiXunBannerReq {
    /**
     * Banner 类型 0-横幅 1-全屏 2-插屏
     */
    private Integer type;
    /**
     * 广告位宽，单位像素
     */
    private Integer w;
    /**
     * 广告位高，单位像素
     */
    private Integer h;
    /**
     * 允许的素材格式，多个以逗号分隔：img-图片，
     * html-html 自渲染， 如：img,html
     */
    private String mimes;
}
