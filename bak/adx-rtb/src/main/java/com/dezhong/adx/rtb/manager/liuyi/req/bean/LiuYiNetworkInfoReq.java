package com.dezhong.adx.rtb.manager.liuyi.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/29 15:55.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LiuYiNetworkInfoReq {
    /**
     * 用户外网IP,传移动端的公网ip
     */
    private String ipv4;
    /**
     * 网络连接类型 联网方式。 0 - 未知 1 - wifi 2 - 2G 3 - 3G 4 - 4G 5 - 5G
     */
    private Integer connectType;
    /**
     * 运营商类型 0 - 未知 ,1 - 移动 , 2 - 电信, 3 - 联通 , 4：其他运营商
     */
    private Integer carrier;
    /**
     * 当前连接的运营商基站id
     */
    private String cellularId;
    /**
     * 无线网 ssid 名称
     */
    private String bssid;
    /**
     * wifi 路由的 mac 地址
     */
    private String wifiMac;
}
