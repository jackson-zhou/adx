package com.dezhong.adx.rtb.manager.yunda.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/5/8 11:09.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YunDaAppReq {
    /**
     * 应用id,由medpro平台运营提供
     */
    private String id;
    /**
     * 请求⼴告的 app 应用包名信息
     */
    private String bundle;
    /**
     * 请求⼴告的 app 应用名
     */
    private String name;
    /**
     * App 版本，例如：8.1.2
     */
    private String version;
    /**
     * 渠道
     */
    private String channel;
}
