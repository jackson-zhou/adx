package com.dezhong.adx.rtb.manager.wangxiang.req.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/12/28 16:23.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WangXiangImpressionReq {
    /**
     * 曝光唯一标识ID
     */
    private String id;
    /**
     * Banner Object说明	 (banner、native、video互斥)
     */
    private WangXiangBannerReq banner;
    /**
     * Video Object说明	 (banner、native、video互斥)
     */
    private WangXiangVideoReq video;
    /**
     * Native Object说明	(banner、native、video互斥)
     */
    @JSONField(name = "native")
    private WangXiangNativeReq nativex;
    /**
     * 广告位id（请联系旺翔获取）
     */
    private String tagid;
    /**
     * 底价，单位是分/千次曝光，即CPM
     */
    private Float bidfloor;
    /**
     * 币种，如“CNY”,“USD”
     */
    private String bidfloorcur;
    /**
     * 扩展字段
     */
    private Object ext;
}
