package com.dezhong.adx.rtb.manager.leyi.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.leyi.req.bean.LeYiAppReq;
import com.dezhong.adx.rtb.manager.leyi.req.bean.LeYiDeviceReq;
import com.dezhong.adx.rtb.manager.leyi.req.bean.LeYiExtReq;
import com.dezhong.adx.rtb.manager.leyi.req.bean.LeYiImpReq;
import com.dezhong.adx.rtb.manager.leyi.req.bean.LeYiUserReq;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * <p>
 *
 * @version v.1.0.0
 * @author: Szl
 * @date: 2023/02/13 10:32
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LeYiReq extends BasicBidRequest {
    /**
     * 必填，标识唯一ID
     */
    private String id;
    /**
     * 必填，请求的渠道标识（乐奕
     * 提供）
     */
    private String channel_id;
    /**
     * 必填，请求的渠道标识（乐奕
     * 提供）
     */
    private String app_id;
    /**
     * 必填，数组格式，一个完整的
     * BidRequest 必须包含至少一个 Imp 对象，目前只支持
     */
    private List<LeYiImpReq> imp;
    /**
     * 选填，当前请求发⾃某个应
     * ⽤时，必须提供完整的 App对象
     */
    private LeYiAppReq app;
    /**
     * 必填，发起当前请求的设备信息，Device 对象中包含了
     * 大量必填信息，需要注意
     */
    private LeYiDeviceReq device;
    /**
     * 推荐，推荐填充设备用户(广
     * 告受众)对象
     */
    private LeYiUserReq user;
    /**
     * 推荐，包含特定广告源所需
     * 的参数
     */
    private LeYiExtReq ext;
    /**
     * 可选，交易的最大超时毫秒值(包括网络延迟).不填默认
     * 2000ms
     */
    private Integer tmax;
}
