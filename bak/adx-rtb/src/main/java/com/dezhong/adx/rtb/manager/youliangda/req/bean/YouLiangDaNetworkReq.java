package com.dezhong.adx.rtb.manager.youliangda.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouLiangDaNetworkReq {
    /**
     * 客户端IP
     */
    private String ip;
    /**
     * ⽹络类型
     * 2g、3g、4g、5g、wifi、其它
     */
    private String network;
    /**
     * 是	运营商类型
     * 0=未知，1-移动，2-联通，3-电信
     */
    private Integer carrier;
    /**
     * User Agent
     */
    private String userAgent;
}
