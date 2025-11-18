package com.dezhong.adx.rtb.controller.sanliuling.req.bean;

import lombok.Data;

/**
 * @author Szl
 * @date 2022/3/22 20:49
 */
@Data
public class SanLiuLingAppReq {
    /**
     * 请求⼴告的 app 应用包名信息
     */
    private String pkgName;
    /**
     * 请求⼴告的 app 应用名
     */
    private String appName;
    /**
     * App 版本，例如：8.1.2
     */
    private String version;
    /**
     * 请求⼴告的 app 类目名称
     */
    private String category;
}
