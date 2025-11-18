package com.dezhong.adx.rtb.controller.fanwei.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/7 11:29.
 */
@Data
public class FanWeiDealReq {
    /**
     * deal交易ID
     */
    private String deal_id;
    /**
     * 订单底价
     */
    private Integer deal_floor;
}
