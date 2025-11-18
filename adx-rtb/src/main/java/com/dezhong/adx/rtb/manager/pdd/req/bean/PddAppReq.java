package com.dezhong.adx.rtb.manager.pdd.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PddAppReq {
    /**
     * 在媒体广告平台系统内的应用 id
     */
    private String id;
    /**
     * 应用名称
     */
    private String name;
    /**
     * 应用包名
     */
    private String bundle;
    /**
     * 应用版本
     */
    private String version;
    /**
     * back url 返回 scheme
     */
    private String app_scheme;
}
