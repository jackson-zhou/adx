package com.dezhong.adx.rtb.manager.wangxiang.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.wangxiang.req.bean.WangXiangAppReq;
import com.dezhong.adx.rtb.manager.wangxiang.req.bean.WangXiangDeviceReq;
import com.dezhong.adx.rtb.manager.wangxiang.req.bean.WangXiangImpressionReq;
import lombok.*;

import java.util.List;

/**
 * @author by szl on 2023/12/28 10:21.
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WangXiangReq extends BasicBidRequest {
    /**
     * 请求唯一ID
     */
    private String id;
    /**
     * 旺翔版本号,对接旺翔3.0.0文档版本后的本参数值为：3.0
     */
    private String version;
    /**
     * 曝光对象组,至少一个
     */
    private List<WangXiangImpressionReq> imp;
//private  site;
    /**
     * app信息（非浏览器应用）。如果接入方媒体类型是App，该字段必填
     */
    private WangXiangAppReq app;
    /**
     * 设备信息
     */
    private WangXiangDeviceReq device;
//private user;
    /**
     * 值为0或无此字段时：对链接无限制；
     * 值为1：返回的物料地址和上报地址等链接都必须是https
     */
    private Integer isHttps;
//private  ext;
}
