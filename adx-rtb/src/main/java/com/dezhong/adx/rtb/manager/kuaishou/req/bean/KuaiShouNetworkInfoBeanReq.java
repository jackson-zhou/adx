package com.dezhong.adx.rtb.manager.kuaishou.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl
 * @date 2022/5/23 11:43
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KuaiShouNetworkInfoBeanReq {
    /**
     * 客户端公网 ip 地址，服务端通过 API 接入必须填写，不可以填服务端地址； 如果是客户端直接通过 API 接口请求广告，不要填写这个字段。
     */
    private String ip;
    /**
     * 设备mac 地址
     */
    private String mac;
    /**
     * md5 加密后的设备 mac 地址，建议
     * 优先填写 mac
     */
    private String macMd5;
    /**
     * 网络连接类型，选填 0: 无法探测; 1:
     * 蜂窝数据接入，未知网络类型; 2: 蜂窝数据 2G 网络; 3: 蜂窝数据 3G 网络; 4: 蜂窝数据 4G 网络; 5: 蜂窝数据
     * 5G 网络; 6: LTE 网络; 100: Wi-Fi 网
     * 络接入; 101: 以太网接入
     */
    private Integer connectionType;
    /**
     * 运营商类型，选填 0: 未知运营商; 1:
     * 中国移动; 2: 中国电信; 3: 中国联通;
     * 99: 其他运营商
     */
    private Integer operatorType;
}
