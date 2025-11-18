package com.dezhong.adx.rtb.manager.meitu.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/1/9 11:16.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeiTuAdSlotReq {
    /**
     * 广告位 id，广告管理后台获取
     */
    private String id;
    /**
     * 广告位宽度 （px）
     */
    private Integer ad_width;
    /**
     * 广告位长度 (px)
     */
    private Integer ad_height;
    /**
     * 广告位底价，单位：分
     */
    private Integer bid_floor;
}
