package com.dezhong.adx.rtb.manager.guangdiantong.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl
 * @date 2022/5/30 12:26
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GuangDianTongNetworkBeanReq {
    /**
     * 联网方式。不填写将无广告返回；填未知，会严重影响流量变现效果。
     * 可能取值:
     * 0 - 未知
     * 1 - wifi
     * 2 - 2G
     * 3 - 3G
     * 4 - 4G
     */
    private Integer connect_type;
    /**
     * 运营商。不填写将无广告返回；填未知，会影响流量变现效果。
     * 可能取值:
     * 0 - 未知
     * 1 - 移动
     * 2 - 联通
     * 3 - 电信
     */
    private Integer carrier;
    /**
     * 1.请从服务端获取IP，不要从客户端获取IP
     * 2.优先上报IPV4地址，如果没有则上报IPV6地址
     * 3.请上报公网IP，不要上报内网IP（例如192.168.0.100等）
     * 4.如果X-Forward-For中包含多个公网IP，优先上报第一个公网IP
     */
    private String ip;
    /**
     * 客户端WebView的UserAgent信息
     */
    private String ua;
}
