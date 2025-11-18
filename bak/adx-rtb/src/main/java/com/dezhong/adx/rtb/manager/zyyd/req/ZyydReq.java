package com.dezhong.adx.rtb.manager.zyyd.req;

import com.alibaba.fastjson.annotation.JSONField;
import com.dezhong.adx.rtb.manager.BasicBidRequest;
import lombok.*;

/**
 * @author by cjf on 2021/06/18.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ZyydReq  extends BasicBidRequest {

    /** api版本。形如 major.minor，当前版本取值：1.0 */
    private String version;
    /** 位置ID：应用ID-广告位ID，由章鱼移动广告平台生成， */
    private String slotid;
    /** 请求底价(RTB必填 单位为分) */
    @JSONField(name = "bidfloor")
    private Double bidfloorx;
    /** 手机终端的ip */
    private String ip;
    /** 是否需要https链接的标识，1为需要，0为不需要，默认0 */
    private Integer secure;
    /** 媒体自己的广告位id，如果有明确需要才传 */
//    @JSONField(name = "tagid")
//    private String tagidx;
    /** app信息，内容为json串，使用encodeURIComponent编码。结构定义见下 */
    private String app;
    /** 设备相关信息，内容为json串，使用encodeURIComponent编码。结构定义见下 */
    private String device;
    /** 网络相关信息，内容为json串，结构定义如下 */
    private String network;
    /** 地理位置信息，内容为json串，使用encodeURIComponent编码。结构定义见下 */
    private String gps;

    @JSONField(serialize = false)
    private String impid;

}
