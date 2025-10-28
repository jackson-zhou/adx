package com.dezhong.adx.rtb.manager.pdd.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.pdd.req.bean.*;
import lombok.*;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PddReq extends BasicBidRequest {
    /**
     * 由拼多多分配媒体广告平台的唯一 id.
     */
    private String adx_id;
    /**
     * 每次请求的唯一标识
     */
    private String request_id;
    /**
     * 竞价类型；1 = first price; 2 = second price plus; 默认值 2
     */
    private Integer at;
    /**
     * 标识广告位曝光的 Imp 对象列表
     */
    private List<PddImpReq> imp;
    /**
     * site 流量方对象，只针对 website 流量时存在
     */
    private PddSiteReq site;
    /**
     * app 流量方对象，只针对 app 流量时存在
     */
    private PddAppReq app;
    /**
     * device 对象，描述用户的设备信息
     */
    private PddDeviceReq device;
    /**
     * user 对象，该设备的用户信息，投放受众
     */
    private PddUserReq user;
    /**
     * 扩展信息.json 字符串，媒体广告平台和拼多多约定
     */
    private String ext;
}
