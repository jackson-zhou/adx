package com.dezhong.adx.rtb.manager.guangdiantong.req;

import com.alibaba.fastjson.annotation.JSONField;
import com.dezhong.adx.rtb.manager.BasicBidRequest;
import com.dezhong.adx.rtb.manager.guangdiantong.GuangDianTongConfig;
import lombok.*;

/**
 * @author Szl
 * @date 2022/5/30 11:16
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GuangDianTongReq extends BasicBidRequest {
    /**
     * 协议版本，目前仅支持3.0及以上版本，建议使用最新版本
     */
    private String api_version;
    /**
     * 是否支持HTTPS并且需要HTTPS资源。当支持HTTPS并且需要HTTPS资源时，联盟后台保证返回的图片地址、曝光、点击、转化上报地址均使用HTTPS地址。
     * 注意当app支持HTTPS并且需要HTTPS资源时，联盟后台对某些情况仍然可能返回HTTP资源，开发者必须能兼容处理这些情况：
     * 1. 当请求渲染过的广告（请求参数pos.need_rendered_ad=true）时，返回的html片段中的资源地址可能是HTTP地址。
     * 2. 点击上报时，联盟后台返回的302跳转目标地址（HTTP头部字段Location）可能是HTTP地址。
     */
    private Integer support_https;
    /**
     * 是否请求厂商应用商店下载类广告。当该字段填1时，联盟后台可能返回厂商应用商店下载类广告，回包字段见market_url。
     */
    private Integer support_app_store;
    /**
     * 广告位相关信息。该参数的值是一个经过url编码的json对象，见pos JSON对象。
     */
    private String pos;
    /**
     * 媒体相关信息。该参数的值是一个经过url编码的json对象，见media JSON对象。
     */
    private String media;
    /**
     * 用户设备相关信息。该参数的值是一个经过url编码的json对象，见device JSON对象。
     */
    private String device;
    /**
     * 用户设备网络相关信息。该参数的值是一个经过url编码的json对象，见network JSON对象。
     */
    private String network;
    /**
     * 用户设备实时地理位置相关信息。该参数的值是一个经过url编码的json对象，见geo JSON对象。
     */
    private String geo;
    /**
     * 发起请求时的unix时间戳（精确到毫秒），请使用Asia/Shanghai时区。
     */
    private String time_stamp;
    /**
     * 请求校验字段。
     * sign是合作伙伴重要的身份标识，优量汇会对sign字段进行校验，请妥善保管好优量汇提供的生成sign的关键信息，防止泄露。
     * 一旦发现泄露，请立即联系优量汇运营经理报备处理。
     */
    private String sign;

    @JSONField(serialize = false)
    private GuangDianTongConfig config;
}
