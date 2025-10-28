package com.dezhong.adx.rtb.manager.jinyimu.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl Create on 2022/08/28 11:54
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JinYiMuExtReq {
    /**
     * 是否紧紧https,默认false,如果为true紧紧返回https资源。
     */
    private Boolean issecure;
    /**
     * 是否支持deeplink唤醒,默认true
     */
    private Boolean isdeeplink;
    /**
     * 是否支持微信小程序吊起,默认true
     */
    private Boolean iswxmini;
    /**
     * 是否支持宏替换，默认true
     * <p>
     * 建议支持，否则影响收入...
     */
    private Boolean ismacro;
    /**
     * 是否支持一键下载安装app,默认true
     */
    private Boolean isquickapp;
    /**
     * 是否支持广点通广告下载,默认true
     */
    private Boolean isv2download;
    /**
     * 是否iOS Universal Link(通用链接),默认true
     */
    private Boolean isuniversallink;
}
