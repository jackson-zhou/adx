package com.dezhong.adx.rtb.manager.kuaishou.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.kuaishou.req.bean.*;
import lombok.*;

import java.util.List;

/**
 * @author Szl
 * @date 2022/5/23 11:30
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KuaiShouReq extends BasicBidRequest {
    /**
     * 协议版本号
     */
    private String protocolVersion;
    /**
     * 媒体 App 信息，具体字段参见AppInfo
     */
    private KuaiShouAppInfoBeanReq appInfo;
    /**
     * 媒体广告位信息，具体字段参见
     * ImpInfo
     */
    private List<KuaiShouImpInfoBeanReq> impInfo;
    /**
     * 设备信息，必填，具体字段参见
     * DeviceInfo
     */
    private KuaiShouDeviceInfoBeanReq deviceInfo;
    /**
     * 网络状态信息，具体字段参见
     * NetworkInfo
     */
    private KuaiShouNetworkInfoBeanReq networkInfo;
    /**
     * 地理位置信息，具体字段参见
     * GeoInfo
     */
    private KuaiShouGeoInfoBeanReq geoInfo;
    /**
     * 用户信息，具体字段参见 UserInfo
     */
    private KuaiShouUserInfoBeanReq userInfo;
    /**
     * 用户信息，具体字段参见 UserInfo
     * 屏蔽的创意 id
     */
    private List<Integer> excludeCreativeId;
}
