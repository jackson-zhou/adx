package com.dezhong.adx.rtb.manager.liuyi.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/29 16:00.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LiuYiAppInfoReq {
    /**
     * 应用id(在广告平台申请)
     */
    private String appId;
    /**
     * app 名
     */
    private String appName;
    /**
     * 包名
     */
    private String packageName;
    /**
     * 版本名
     */
    private String versionName;
    /**
     * 版本号
     */
    private Long versionCode;
}
