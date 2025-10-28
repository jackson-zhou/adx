package com.dezhong.adx.rtb.manager.baixun.res;

import com.dezhong.adx.rtb.manager.baixun.res.bean.BaiXunSeatBidRes;
import lombok.Data;

import java.util.List;

@Data
public class BaiXunRes {
    /**
     * 错误代码，0-参与竞价，非 0 放弃竞价
     */
    private Integer errorcode;
    /**
     * 竞价请求 id，要求与 BidRequest 一致
     */
    private String requestid;
    /**
     * 竞价响应 id
     */
    private String bidid;
    /**
     * 竞价响应席位数组，有且只有一个成员
     */
    private List<BaiXunSeatBidRes> seatbid;
    /**
     * 扩展信息
     */
    private String ext;
}
