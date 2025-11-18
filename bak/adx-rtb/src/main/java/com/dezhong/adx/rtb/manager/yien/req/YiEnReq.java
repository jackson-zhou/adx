package com.dezhong.adx.rtb.manager.yien.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.yien.req.bean.YiEnAdSlotReq;
import com.dezhong.adx.rtb.manager.yien.req.bean.YiEnAppReq;
import com.dezhong.adx.rtb.manager.yien.req.bean.YiEnDeviceReq;
import com.dezhong.adx.rtb.manager.yien.req.bean.YiEnUserReq;
import lombok.*;

/**
 * @author Szl Create on 2022/10/04 12:58
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YiEnReq extends BasicBidRequest {
    /**
     * 自定义的请求 id，开发者自行生成需，保证其唯一性
     */
    private String requestId;
    /**
     * 此 API 的版本
     */
    private String apiVersion;
    /**
     * 流量类型:app 或者 wap
     */
    private String sourceType;
    /**
     * User-Agent
     */
    private String userAgent;
    /**
     * 设备的 ip，用于定位
     */
    private String ip;
    /**
     * 用户基本信息, 详细字段见:User 对象
     */
    private YiEnUserReq userInfoParam;
    /**
     * app 对象
     */
    private YiEnAppReq appInfoParam;
    /**
     * 移动设备的信息。需 供字段详见:device 对象
     */
    private YiEnDeviceReq deviceInfoParam;
    /**
     * 广告位的信息
     */
    private YiEnAdSlotReq adSlotInfoParam;
    /**
     * 是否支持 deeplink，如果支持， 需要填写 true
     */
    private Boolean isSupportDp;
}
