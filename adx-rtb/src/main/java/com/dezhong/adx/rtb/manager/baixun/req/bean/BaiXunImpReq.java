package com.dezhong.adx.rtb.manager.baixun.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BaiXunImpReq {
    /**
     * 标识该广告位本次竞价请求的唯一 id
     */
    private String id;
    /**
     * 广告位唯一标识
     */
    private String tagid;
    /**
     * 千次展现单价，单位人民币分
     */
    private Integer bidfloor;
    /**
     * Banner 广告位信息. banner 和native_ad、video
     * 只会存在其一
     */
    private BaiXunBannerReq banner;
    /**
     * Native 广告位信息 banner 和 native_ad、video
     * 只会存在其一
     */
    private BaiXunNativeReq native_ad;
    /**
     * 视频广告位信息
     */
    private BaiXunVideoReq video;
    /**
     * 广告位实际尺寸宽，单位像素
     */
    private Integer w;
    /**
     * 广告位实际尺寸高，单位像素
     */
    private Integer h;
    /**
     * 扩展信息
     */
    private String ext;
}
