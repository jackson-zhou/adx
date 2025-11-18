package com.dezhong.adx.rtb.manager.wangxiang.res;

import com.dezhong.adx.rtb.manager.wangxiang.res.bean.WangXiangSeatBidRes;
import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/12/28 18:08.
 */
@Data
public class WangXiangRes {
    /**
     * 对应BidRequest.id
     */
    private String id;
    /**
     * seatBid对象数组，如果参与竞价至少返回一个
     */
    private List<WangXiangSeatBidRes> seatbid;
    /**
     * 系统竞价产生的响应ID，用于日志与追踪
     */
    private String bidid;
    /**
     * 币种，如“CNY”,“USD”
     */
    private String cur;
    /**
     * 扩展字段
     */
    private Object ext;
}
