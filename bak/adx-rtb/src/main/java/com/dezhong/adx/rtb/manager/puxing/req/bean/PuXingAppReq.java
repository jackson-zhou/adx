package com.dezhong.adx.rtb.manager.puxing.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/27 12:05.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PuXingAppReq {
    /**
     * 必填，应用名称不可以为空
     */
    private String appName;
    /**
     * 必填，APP应用的版本，例如:8.5.3
     */
    private String appVersion;
    /**
     * 必填，应用版本号,来源于 manifest 的 versionCode。如 119
     */
    private Integer app_version_code;
    /**
     * 必填，应用版本,来源 于 manifest 的 versionName ，而不是versionCode如3.5.6
     */
    private String app_version_name;
    /**
     * 非必填，是否⽀持deeplink调起。 1：⽀持；0：不⽀持，默认为0不⽀持
     */
    private Integer dpSupport;
    /**
     * 必填，应用包名不可以为空
     */
    private String packageName;
    /**
     * 非必填，应⽤市场下载链接，App应⽤市场下载链接，安卓为应⽤宝，豌⾖荚等⼤师⽤市场，iOS为AppStore
     */
    private String storeUrl;
    /**
     * 非必填，是否支持 universal link：0=不支持；1=支持，默认为0不⽀持
     */
    private Integer support_universal;
    /**
     * 非必填，是否⽀持视频⼴告. 1：⽀持, 0：不⽀持，默认为0不⽀持
     */
    private Integer videoSupport;
}
