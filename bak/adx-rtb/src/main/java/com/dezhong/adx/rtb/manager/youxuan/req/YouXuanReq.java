package com.dezhong.adx.rtb.manager.youxuan.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.youxuan.req.bean.*;
import lombok.*;

import java.util.List;

/**
 * @author Szl Create on 2022/10/07 13:55
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouXuanReq extends BasicBidRequest {
    /**
     * 请求 id，唯一标识一次广告请求；由媒体侧生
     * 成，请确保全局唯一
     */
    private String id;
    /**
     * 协议版本，此处填写：1.2
     */
    private String version;
    /**
     * 展现广告资源位描述
     */
    private List<YouXuanImpReq> imp;
    /**
     * App 信息
     */
    private YouXuanAppReq app;
    /**
     * Wap、PC 时必填；其他可选 【注意： 当携带site 结构时，必须填充 user 结构中的 id 字
     * 段】
     */
    private YouXuanSiteReq site;
    /**
     * 设备信息，移动端（填充 app 字段时）必填;其
     * 他可选
     */
    private YouXuanDeviceReq device;
    /**
     * 用户信息
     */
    private YouXuanUserReq user;
    /**
     * 内容页或者信息流上下文信息
     */
    private YouXuanContentReq content;
}
