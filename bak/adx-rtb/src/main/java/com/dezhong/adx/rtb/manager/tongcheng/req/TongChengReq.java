package com.dezhong.adx.rtb.manager.tongcheng.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.tongcheng.req.bean.*;
import lombok.*;

/**
 * @author by szl on 2023/2/6 19:36.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TongChengReq extends BasicBidRequest {
    /**
     * app包信息
     */
    private TongChengAppReq app;
    /**
     * 设备信息
     */
    private TongChengDeviceReq device;
    /**
     * 广告合约信息
     */
    private TongChengImpressionReq imp;
    /**
     * 广告位ID
     */
    private String positionId;
    /**
     * 当前时间戳（13位毫秒时间）
     */
    private Long timestamp;
    /**
     * 请求唯一ID（32或36位UUID）
     */
    private String uuid;
    /**
     * 用户信息
     */
    private TongChengUserReq user;
    /**
     * JAID android不传，ios必传
     */
    private TongChengJaidReq jaid;
}
