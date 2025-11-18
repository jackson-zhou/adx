package com.dezhong.adx.rtb.manager.youliangda.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.youliangda.req.bean.*;
import lombok.*;

@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouLiangDaReq extends BasicBidRequest {
    /**
     * 协议版本号，⼀般为8位⽇期如：20221031
     */
    private String version;
    /**
     * app object，客户端app的包体信息
     */
    private YouLiangDaAppReq app;
    /**
     * device object，客户端设备信息
     */
    private YouLiangDaDeviceReq device;
    /**
     * network object，客户端的⽹络环境信息
     */
    private YouLiangDaNetworkReq network;
    /**
     * gps object，⽤户设备的GPS定位信息
     */
    private YouLiangDaGpsReq gps;
    /**
     * ad area object，⼴告位信息，⼴告ID、⻓、宽
     */
    private YouLiangDaAdAreaReq adArea;
    /**
     * bidding object，实时竞价信息
     * ⾮竞价类（RTB）预算勿传
     */
    private YouLiangDaBiddingReq bidding;
    /**
     * 请求超时时间（毫秒）
     */
    private Integer timeOut;
    /**
     * 请求时间戳（毫秒）
     */
    private String timestamp;
}
