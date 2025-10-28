package com.dezhong.adx.rtb.manager.kuaishou.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl
 * @date 2022/5/23 11:32
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class KuaiShouAppPackageNameBeanReq {
    /**
     * app 名称
     */
    private String appName;
    /**
     * app 包名
     */
    private String pkgName;
    /**
     * app 版本号
     */
    private String appVersion;
    /**
     * 是否系统预装 app
     */
    private Integer system_app;
    /**
     * 首次安装的时间戳， the milliseconds since January 1,
     * 1970, 00:00:00
     * GMT.
     * (java.util.Date)
     */
    private Long firstInstallTime;
    /**
     * 最后升级更新的时间戳the milliseconds since January 1,
     * 1970, 00:00:00
     * GMT.
     * (java.util.Date)
     */
    private Long lastUpdateTime;
}
