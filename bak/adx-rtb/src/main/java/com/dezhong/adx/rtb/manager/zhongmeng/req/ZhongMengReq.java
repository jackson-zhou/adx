package com.dezhong.adx.rtb.manager.zhongmeng.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.zhongmeng.req.bean.*;
import lombok.*;

/**
 * @author by szl on 2023/11/27 15:10.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ZhongMengReq extends BasicBidRequest {
    /**
     * 广告位请求配置数据
     */
    private ZhongMengReqInfoReq reqInfo;
    /**
     * 广告位基本信息
     */
    private ZhongMengAdSlotInfoReq adSlotInfo;
    /**
     * 手机的相关配置
     */
    private ZhongMengMobileInfoReq mobileInfo;
    /**
     * 用户的基本信息
     */
    private ZhongMengUserInfoReq userInfo;
    /**
     * 当前网络连接信息
     */
    private ZhongMengNetWorkInfoReq networkInfo;
    /**
     * 定位数据
     */
    private ZhongMengCoordinateInfoReq coordinateInfo;
}
