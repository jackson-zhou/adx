package com.dezhong.adx.rtb.manager.yien.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl Create on 2022/10/04 13:20
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YiEnAppReq {
    /**
     * 广告位 id(联系平台商务人员获取)
     */
    private String appId;
    /**
     * app 名称
     */
    private String appName;
    /**
     * app 包名，(iOS 填写 bundleID,
     */
    private String packageName;
    /**
     * 安卓填写包名）
     */
    private String appCategory;
    /**
     * app 类型
     */
    private String version;
    /**
     * app 版本
     */
    private String latitude;
    /**
     * 纬度
     */
    private String longitude;
    /**
     * 经度
     */
    private String storeUrl;
}
