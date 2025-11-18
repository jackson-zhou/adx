package com.dezhong.adx.rtb.manager.ltmb.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2024/4/2 10:53.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LtmbNetworkReq {
    /**
     * 网络连接类型
     * 0- 未知
     * 1-Ethernet 以太网
     * 2-WIFI
     * 3-移动网络， 未知
     * 4-移动网络-2G
     * 5-移动网络-3G
     * 6-移动网络-4G
     * 7-移动网络-5G
     */
    private Integer connection_type;
    private String ip;
    private String ipv6;
    /**
     * 运营商, 参考
     * 0-未知
     * 1-移动
     * 2-联通
     * 3-电信
     */
    private Integer carrier;
}
