package com.dezhong.adx.rtb.manager.liuyi.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.liuyi.req.bean.*;
import lombok.*;

import java.util.List;

/**
 * @author by szl on 2023/3/29 17:59.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LiuYiJsonReq extends BasicBidRequest {
    /**
     * 广告位信息
     */
    private LiuYiAdslotInfoReq adSlot;
    /**
     * 媒体信息
     */
    private LiuYiAppInfoReq app;
    /**
     * 设备信息
     */
    private LiuYiDeviceInfoReq device;
    /**
     * 网络信息
     */
    private LiuYiNetworkInfoReq network;
    /**
     * 定位信息
     */
    private LiuYiGpsInfoReq gps;
    /**
     * 用户安装包名列表(非系统应用)
     */
    private List<String> installedSet;
}
