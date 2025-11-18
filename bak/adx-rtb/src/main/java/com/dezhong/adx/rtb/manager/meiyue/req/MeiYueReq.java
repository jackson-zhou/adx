package com.dezhong.adx.rtb.manager.meiyue.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.meiyue.req.bean.*;
import lombok.*;

import java.util.List;

/**
 * @author by szl on 2023/3/24 10:59.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeiYueReq extends BasicBidRequest {
    /**
     * 请求 ID，与应该 id 对应
     */
    private String id;
    /**
     * Imp
     */
    private List<MeiYueImpReq> imp;
    /**
     * App 信息
     */
    private MeiYueAppReq app;
    /**
     * 设备信息，对于 App 媒体必填
     */
    private MeiYueDeviceReq device;
    /**
     * 站点信息，对于 JS 广告必填
     */
    private MeiYueSiteReq site;
    /**
     * 用户信息
     */
    private MeiYueUserReq user;
}
