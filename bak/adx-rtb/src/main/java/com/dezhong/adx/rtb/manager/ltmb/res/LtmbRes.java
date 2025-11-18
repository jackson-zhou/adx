package com.dezhong.adx.rtb.manager.ltmb.res;

import com.dezhong.adx.rtb.manager.ltmb.res.bean.LtmbSeatBidRes;
import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2024/4/2 10:41.
 */
@Data
public class LtmbRes {
    /**
     * 请求 ID
     */
    private String id;
    /**
     * 错误状态码
     */
    private Integer nbr;
    /**
     * SeatBid 对象信息
     */
    private List<LtmbSeatBidRes> seatbid;
}
