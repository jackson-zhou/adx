package com.dezhong.adx.rtb.manager.sanliuling.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.pdd.req.bean.*;
import com.dezhong.adx.rtb.manager.sanliuling.req.bean.*;
import lombok.*;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SanliulingReq extends BasicBidRequest {
    /**
     * 请求的唯一id，32个字节的字符串，由流量方生成。
     * 生成规则：MD5（设备号+APP包名+时间戳（毫秒））
     * 必填
     */
    private String bid;

    /**
     * 广告请求客户端需要上传的user-agent
     * 必填
     */
    private String ua;

    /**
     * App对象，媒体能够提供的关于APP应用的一些信息
     * 必填
     */
    private SanliulingAppReq app;

    /**
     * Device对象，媒体能够提供的系统设备信息
     * 必填
     */
    private SanliulingDeviceReq device;

    /**
     * Network对象，网络环境信息
     * 必填
     */
    private SanliulingNetworkReq network;

    /**
     * GPS对象定位信息，用于辅助触发LBS广告
     * 非必填
     */
    private SanliulingGpsReq gps;

    /**
     * Adspace对象列表，媒体能够提供的广告位信息
     * 必填
     */
    private List<SanliulingAdspaceReq> adspaces;

    /**
     * 浏览器user-agent,格式同ua
     * 非必填
     */
    private String browser_ua;

    /**
     * 标记返回链接是否必须https,0:是，1:否
     * 如果不传递，服务器默认写1
     * 非必填
     */
    private Integer secure = 1;
}
