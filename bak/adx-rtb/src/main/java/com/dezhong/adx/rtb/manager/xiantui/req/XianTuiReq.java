package com.dezhong.adx.rtb.manager.xiantui.req;

import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.xiantui.req.bean.*;
import lombok.*;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XianTuiReq extends BasicBidRequest {
    /**
     * 标识一次请求的唯一 id
     */
    private String id;
    /**
     * 广告位信息
     * 一次 BidRequest 至少包含一个 imp 对象【暂时只支持一个】
     */
    private List<XianTuiImpReq> imp;
    /**
     * 站点信息只有当前广告位展现在某个站点时，该对象才会 被设置
     */
    private List<XianTuiSiteReq> site;
    /**
     * app 信息
     * 只有当前广告位展现在某个 app 时，该对象才会被设置
     */
    private XianTuiAppReq app;
    /**
     * 设备信息
     */
    private XianTuiDeviceReq device;
    /**
     * 用户信息
     */
    private XianTuiUserReq user;
    /**
     * 拒绝的广告主分类，见 X.2ContentCategories
     */
    private List<String> bcat;
    /**
     * 拒绝的广告主域名
     */
    private List<String> badv;
    /**
     * 拒绝的广告关键词
     */
    private List<String> bkw;
    /**
     * 测试模式,SSP 仍然会返回响应。该模式通常被用来测试 媒 体 与 SSP 的 接 口 是 否 正 常 工 作 以 及 延 时(default=false)
     */
    private Boolean test;
    /**
     * 最大等待响应时间,单位毫秒
     */
    private Integer tmax;
    /**
     * 支持的成交币种列表(根据 ISO-4217)目前支持人民币
     */
    private List<String> cur;
    /**
     * 扩展字段
     */
    private Object ext;
}
