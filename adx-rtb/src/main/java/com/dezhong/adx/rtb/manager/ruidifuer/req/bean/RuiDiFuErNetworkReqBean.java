package com.dezhong.adx.rtb.manager.ruidifuer.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class RuiDiFuErNetworkReqBean {
    /*	必填	公网 IPv4 地址	120.229.235.242*/
    private String ipv4;
    /*	选填 公网ipv6 地址	2408:8456:2c32:ab85:d9ce:ba91:5bcb:b892*/
    private String ipv6;
    /*	必填  	网络类型 0	无法探测网络状态; 1	蜂窝数据接入; 2：2G 网络; 3： 3G 网络; 4： 4G 网; 5： 5G 网络; 100：Wi-Fi 网络 101：以太网接入; 999：未知新类型	4*/
    private Integer connection_type;
    /*	必填	运营商类型 0：未知运营商; 1: 中国移动; 2: 中国电信; 3: 中国联通; 99: 其他运营商;	1*/
    private Integer operator_type;
    /*	选填	基站 Id*/
    private String cellular_id;
    /*	选填	移动国家码	460*/
    private String mcc;
    /*	选填	移动网络码	00*/
    private String mnc;
}
