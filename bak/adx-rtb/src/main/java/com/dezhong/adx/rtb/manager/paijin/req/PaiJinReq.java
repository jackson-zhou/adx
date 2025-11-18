package com.dezhong.adx.rtb.manager.paijin.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.paijin.req.bean.*;
import lombok.*;

/**
 * @author by szl on 2023/10/13 16:31.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaiJinReq extends BasicBidRequest {
    /**
     *请求 ID，需要保证唯一
     */
    private String requestId;
    /**
     *代码位 ID，需运营后台配置
     */
    private String channelId;
    /**
     *是否使用 HTTPS
     */
    private Integer secure;
    /**
     *设备相关信息
     */
    private PaiJinDeviceReq device;
    /**
     *应用相关信息
     */
    private PaiJinAppReq app;
    /**
     *
     网络相关信息
     */
    private PaiJinNetworkReq network;
    /**
     *
     用户属性	建议填写，有助于提升广告收益
     */
    private PaiJinUserReq user;
    /**
     *
     广告竞价底价
     竞价情况下必填，否

     则会导致收益异常
     */
    private Integer floorPrice;
    /**
     *扩展信息占位符
     */
    private PaiJinExtReq ext;
}
