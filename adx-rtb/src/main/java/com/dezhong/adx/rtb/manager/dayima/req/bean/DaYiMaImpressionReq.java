package com.dezhong.adx.rtb.manager.dayima.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl
 * @date 2022/4/24 15:02
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DaYiMaImpressionReq {
    /**
     * 展示ID，唯一标识一个展示;由媒体侧生成，请确保全局唯一
     */
    private String impid;
    /**
     * 底价，单位：分/千次（人民币），即CPM
     */
    private Double bidfloor;
//private DaYiMaNative_adReq banner_ad;
    /**
     *
     */
    private DaYiMaNative_adReq native_ad;
    /**
     * 是否支持宏替换，宏定义参考宏替换
     * 0：不支持 （默认）
     * 1：支持
     */
    private Integer macro;
    /**
     * 是否支持呼起广告主app。只有native广告支持
     * 0：不返回（默认）
     * 1：返回deeplink url
     */
    private Integer isdeeplink;
    /**
     * 要求创意中只包含 https（曝光检测、点击、素材url等均为https）
     * 0：http或https的创意
     * 1：仅包含https的创意
     */
    private Integer secure;
    /**
     * 内容页或信息流上下文信息
     */
    private DaYiMaContextReq context;
}
