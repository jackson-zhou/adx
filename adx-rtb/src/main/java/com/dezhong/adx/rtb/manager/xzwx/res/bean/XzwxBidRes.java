package com.dezhong.adx.rtb.manager.xzwx.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/10/18 10:56.
 */
@Data
public class XzwxBidRes {
    /**
     * 请求 ID
     */
    private String request_id;
    /**
     * 广告信息
     */
    private List<XzwxAdsRes> ads;
}
