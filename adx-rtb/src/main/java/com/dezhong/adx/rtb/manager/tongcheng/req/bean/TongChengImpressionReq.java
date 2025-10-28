package com.dezhong.adx.rtb.manager.tongcheng.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/2/6 19:48.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TongChengImpressionReq {
    /**
     * 广告宽度
     */
    private Integer width;
    /**
     * 广告高度
     */
    private Integer height;
    /**
     * 广告宽度比
     */
    private Integer widthRatio;
    /**
     * 广告高度比
     */
    private Integer heightRatio;
}
