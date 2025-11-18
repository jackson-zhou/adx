package com.dezhong.adx.rtb.manager.ltmb.req;

import com.alibaba.fastjson.annotation.JSONField;
import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.ltmb.req.bean.*;
import lombok.*;

/**
 * @author by szl on 2024/4/2 10:42.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LtmbReq extends BasicBidRequest {
    /**
     * 请求 id，唯-标识-次广告请求；由媒体侧生
     * 成，请确保全局唯-
     */
    private String Id;
    /**
     * 接口版本号，填 1.1
     */
    private String version;
    /**
     * 设备信息
     */
    private LtmbDeviceReq device;
    /**
     * 网络信息
     */
    private LtmbNetworkReq network;
    /**
     * 位置信息
     */
    private LtmbGeoReq geo;
    /**
     * APP 信息
     */
    private LtmbAppReq app;
    /**
     * 广告位曝光的 imp 对象
     */
    private LtmbImpReq imp;
    /**
     * 用户画像
     */
    private LtmbUserReq user;
    /**
     * 价格， 单位分
     */
    @JSONField(name = "bidfloor")
    private String bidfloorx;
}
