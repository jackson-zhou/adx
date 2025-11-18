package com.dezhong.adx.rtb.manager.luoying.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.luoying.req.bean.LuoYingAppReq;
import com.dezhong.adx.rtb.manager.luoying.req.bean.LuoYingDeviceRes;
import com.dezhong.adx.rtb.manager.luoying.req.bean.LuoYingMediaReq;
import com.dezhong.adx.rtb.manager.luoying.req.bean.LuoYingNetworkRes;
import lombok.*;

/**
 * @author by szl on 2024/3/11 15:39.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LuoYingReq extends BasicBidRequest {
    /**
     * 文档版本，10.0
     */
    private String apiv;
    /**
     * 媒体请求超时时间,单位ms
     */
    private String time;
    /**
     * 合作方式
     * 0:cps
     * 1:固价
     * 2:rtb竞价
     */
    private String type;
    /**
     * 竞价价格,单位元,竞价时必填
     */
    private Float price;
    /**
     * 媒体信息对象
     */
    private LuoYingMediaReq media;
    /**
     * app信息对象
     */
    private LuoYingAppReq app;
    /**
     * 设备信息对象
     */
    private LuoYingDeviceRes device;
    /**
     * 网络信息对象
     */
    private LuoYingNetworkRes network;
}
