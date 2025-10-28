package com.dezhong.adx.rtb.manager.pdd.res.bean;

import lombok.Data;

import java.util.List;

@Data
public class PddSeatbidRes {
    /**
     * 与 request 中的 imp 对应,返回参与竞价的 bid 对象列表
     */
    private List<PddBidRes> bid;
    /**
     * 拼多多在媒体广告平台系统内的广告主 id
     */
    private String seat;
}
