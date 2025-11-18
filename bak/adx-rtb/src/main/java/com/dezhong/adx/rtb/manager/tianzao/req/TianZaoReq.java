package com.dezhong.adx.rtb.manager.tianzao.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.tianzao.req.bean.TianZaoAdSlotReqBean;
import com.dezhong.adx.rtb.manager.tianzao.req.bean.TianZaoAppReqBean;
import com.dezhong.adx.rtb.manager.tianzao.req.bean.TianZaoDeviceReqBean;
import com.dezhong.adx.rtb.manager.tianzao.req.bean.TianZaoUserReqBean;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @author by wenfang.shen on 2022/10/9
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TianZaoReq extends BasicBidRequest {
    /*	Required	自定义的请求 id，开发者自行生成需，保证其唯一性 */
    private String requestId;
    /*	Required	此 API 的版本，例：1.0 */
    private String apiVersion;
    /*	Optional	流量类型:app 或者 wap */
    private String sourceType;
    /*	Required	User-Agent */
    private String userAgent;
    /*	Required	设备的 ip，用于定位 */
    private String ip;
    /*	Required	是否支持 deeplink，如果支持，需要填写 true */
    private Boolean isSupportDp;
    /*	Optional	用户基本信息, 详细字段见:User对象 */
    private TianZaoUserReqBean userInfoParam;
    /*	Required	app 对 象 */
    private TianZaoAppReqBean appInfoParam;
    /*	Required	移动设备的信息。需 供字段详见:device 对象 */
    private TianZaoDeviceReqBean deviceInfoParam;
    /*	Required	广告位的信息 */
    private TianZaoAdSlotReqBean adSlotInfoParam;
}
