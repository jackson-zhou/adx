package com.dezhong.adx.rtb.manager.baixun.res.bean;

import lombok.Data;

import java.util.List;

@Data
public class BaiXunSeatBidRes {
    /**
     * 竞价响应子数组，有且只有一个成员
     */
    private List<BaiXunBidRes> bid;
}
