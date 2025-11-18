package com.dezhong.adx.rtb.manager.szyd.res;

import com.dezhong.adx.rtb.manager.szyd.res.bean.SZYDSeatBidRes;
import lombok.Data;

/**
 * @author by szl on 2024/1/3 9:57.
 */
@Data
public class SZYDRes {
    /**
     * 对应请求中的 Bid Request 的 id
     */
    private String id;
    /**
     * 响应交易对象，查看 SeatBid 对象， 没有且 code为0表⽰未填充
     */
    private SZYDSeatBidRes seatbid;
    /**
     * 本次响应标识 ID，⽤于⽇志和后续调试
     */
    private String bidid;
    /**
     * 0 表⽰正常，其他的请⻅附录，表⽰异常值
     */
    private Integer code;
    /**
     * 短时屏蔽状态， 0 不屏蔽 1 设备号屏蔽
     */
    private Integer nbs;
    /**
     * 短时屏蔽时间，单位s
     */
    private Integer nbt;
}
