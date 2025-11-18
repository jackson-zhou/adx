package com.dezhong.adx.rtb.manager.youxuan.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl Create on 2022/10/07 14:17
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouXuanDealReq {
    /**
     * 交易 id
     */
    private String id;
    /**
     * 底价，单位：千次分（人民币）
     */
    private Double bidfloor;
}
