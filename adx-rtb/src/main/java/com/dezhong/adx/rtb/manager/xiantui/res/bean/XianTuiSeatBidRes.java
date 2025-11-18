package com.dezhong.adx.rtb.manager.xiantui.res.bean;

import lombok.Data;

import java.util.List;

@Data
public class XianTuiSeatBidRes {
    /**
     * 广告请求信息
     */
    private List<XianTuiBidRes> bid;
    /**
     * 一般设置成广告主 id, 用于
     * logging/tracking
     */
    private String seat;
}
