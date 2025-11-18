package com.dezhong.adx.rtb.manager.baixun.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BaiXunAppReq {
    /**
     * App ID
     */
    private String id;
    /**
     * App 名称
     */
    private String name;
    /**
     * App 包名
     */
    private String bundle;
    /**
     * App 版本
     */
    private String ver;
    /**
     * App 域名
     */
    private String domain;
    /**
     * 应用商店地址
     */
    private String storeurl;
    /**
     * 行业代码
     */
    private String cat;
    /**
     * App 关键字
     */
    private String keywords;
    /**
     * 0-免费 1-付费
     */
    private Integer paid;
}
