package com.dezhong.adx.rtb.manager.xzwx.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/10/16 12:28.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XzwxAdNetworkReq {
    /**
     * ipv4 地址
     */
    private String ipv4;
    /**
     * ipv6 地址
     */
    private String ipv6;
    /**
     * 网络连接类型0:未知 1:Wifi
     * 2:蜂窝网络
     *
     * 3:2G
     *
     * 4:3G
     *
     * 5:4G
     *
     * 6:5G'
     */
    private Integer connection_type;
    /**
     * 运营商代码0:未知,
     * 1:  中  国  移  动 ( China Mobile)
     * 2:  中  国  联  通 ( China Unicom)
     * 3:  中  国  电  信 (China Telecom)
     * 4:  中  国  铁  通 ( China Tietong)'
     */
    private Integer operator_type;
}
