package com.dezhong.adx.rtb.manager.szyd.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2024/1/3 10:20.
 */
@Data
public class SZYDSeatBidRes {
    /**
     * 对应 imp 的 bid 信息，查看 Bid 对象
     */
    private List<SZYDBidRes> bid;
}
