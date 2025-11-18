package com.dezhong.adx.rtb.manager.paijin.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/10/13 16:49.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaiJinAppReq {
    /**
     * 1.android 设备：使⽤package name
     *
     * 2.ios 设备：使
     * ⽤bundle id
     */
    private String bundle;
    /**
     * 应用名称
     */
    private String appName;
    /**
     * App 版本
     */
    private String version;
}
