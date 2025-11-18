package com.dezhong.adx.rtb.manager.yunda.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.yunda.req.bean.YunDaAppReq;
import com.dezhong.adx.rtb.manager.yunda.req.bean.YunDaDeviceReq;
import lombok.*;

/**
 * @author by szl on 2023/5/8 11:08.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YunDaReq extends BasicBidRequest {
    /**
     * 请求唯一标识，32位随机数
     */
    private String requestId;
    /**
     * 广告位id,由medpro平台运营提供
     */
    private String placeId;
    /**
     * 设备相关信息
     */
    private YunDaDeviceReq device;
    /**
     * app 信息
     */
    private YunDaAppReq app;
    /**
     * 请求超时毫秒数
     */
    private Integer timeout;
    /**
     * 0:固价,1:竞价.竞价时必填price价格
     */
    private String settleType;
    /**
     * 广告出价,单位:分,竞价广告必填
     */
    private String price;
}
