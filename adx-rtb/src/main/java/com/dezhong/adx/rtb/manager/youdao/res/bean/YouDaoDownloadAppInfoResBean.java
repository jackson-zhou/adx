package com.dezhong.adx.rtb.manager.youdao.res.bean;

import lombok.Data;

/**
 * @author by cjf on 2023/01/05.
 */
@Data
public class YouDaoDownloadAppInfoResBean {

    /** 应用权限链接 */
    private String appPermission;
    /** 隐私政策链接。 */
    private String privacyPolicy;
    /** 应用开发者名称。 */
    private String developerName;
    /** 应用名称。 */
    private String appTitle;
    /** 应用图标。 */
    private String appIconImage;
    /** 应用版本号。 */
    private String appVersion;

}
