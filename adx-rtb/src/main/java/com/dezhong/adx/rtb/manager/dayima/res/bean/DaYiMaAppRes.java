package com.dezhong.adx.rtb.manager.dayima.res.bean;

import lombok.Data;

/**
 * @author Szl
 * @date 2022/4/24 15:43
 */
@Data
public class DaYiMaAppRes {
    /**
     * app名称
     */
    private String appName;
    /**
     * 包名
     */
    private String packageName;
    /**
     * app版本
     */
    private String appVersion;
    /**
     * 图标url
     */
    private String iconImage;
    /**
     * 开发者
     */
    private String appDeveloper;
    /**
     * 隐私协议url
     */
    private String appPrivacyAgreement;
    /**
     * 权限url
     */
    private String appAuthority;
}
