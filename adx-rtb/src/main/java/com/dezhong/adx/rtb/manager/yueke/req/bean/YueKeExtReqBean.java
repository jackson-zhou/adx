package com.dezhong.adx.rtb.manager.yueke.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueKeExtReqBean {
    /* Y    是否支持落地页或上报地址 302 重定向? 0:不支持，1:支持，-1: 不限制*/
    private Integer rdt      ;
    /* Y    是否支持 Https 协议落地页和事件上报? 0:不支持，1:支持，-1:不限制*/
    private Integer https    ;
    /* Y    是否支持深度链接调起?  0:不支持三方应用调起，1: 支持三方应用调起，-1:不限制*/
    private Integer deepLink ;
    /* Y    是否支持一键下载? 0:不支持一键下载，1:支持一键下载，-1:不限制*/
    private Integer download ;
    /* Y    是否支持 HtML 代码渲染展示?  0: 不支持，1: 支持，2: 物料组合与 HTML 均支持*/
    private Integer admt     ;
    /* Y    是否支持激励视频尾帧页面 HtML 加载渲染?  0: 不支持，1: 支持，2: 物料组合与 HTML 均支持*/
    private Integer vech     ;
    /* Y    是否支持激励视频页面 VAST 协议?  0: 不支持，1: 支持，2: 物料组合与 VAST 均支持*/
    private Integer vecv     ;
}
