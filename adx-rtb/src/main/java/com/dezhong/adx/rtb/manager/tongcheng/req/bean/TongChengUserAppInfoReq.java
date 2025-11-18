package com.dezhong.adx.rtb.manager.tongcheng.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/2/6 19:44.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TongChengUserAppInfoReq {
    /**
     * APP 名称
     */
    private String appName;
    /**
     * APP 包名
     */
    private String appPackage;
    /**
     * APP 版本
     */
    private String appVersion;
    /**
     * 是否是系统 APP,1是，2不是
     */
    private Integer systemApp;
    /**
     * 首次安装时间戳 the milliseconds since January 1,
     * 1970, 00:00:00 GMT.(java.util.Date)
     */
    private String firstInstallTime;
    /**
     * 最后更新时间 the milliseconds since January 1,
     * 1970, 00:00:00 GMT.(java.util.Date)
     */
    private String lastUpdateTime;
}
