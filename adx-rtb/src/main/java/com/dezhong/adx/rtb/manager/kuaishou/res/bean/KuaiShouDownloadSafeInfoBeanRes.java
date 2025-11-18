package com.dezhong.adx.rtb.manager.kuaishou.res.bean;

import lombok.Data;

/**
 * @author Szl
 * @date 2022/5/23 17:07
 */
@Data
public class KuaiShouDownloadSafeInfoBeanRes {
    /**
     * 权限信息，android 才
     * 会填充值
     */
    private String permissionInfo;
    /**
     * 隐私政策的 url, android 才会填充值
     */
    private String appPrivacyUrl;
    /**
     * 下载弹窗，0-不弹，1- 弹，2-非wifi 下弹，默认值为 0,支持 posId 配置
     */
    private Integer windowPopType;
    /**
     * 配置下载弹窗的 h5 链
     * 接
     */
    private String windowPopUrl;
    /** 下载二次确认弹窗开关 */
    private Boolean secWindowPopSwitch;
    /** 非 wifi 下载二次确认弹窗开关 */
    private Boolean secWindowPopNoWifiSwitch;
    /**
     * 支持暂停广告下载，支持posId 配置
     */
    private Boolean downloadPauseEnable;
    /**
     * 跑马灯开关，支持
     * posId 配置
     */
    private Boolean webPageTipbarSwitch;
    /**
     * 落地页兜底文案，当跑马灯开关打开时展示； 支持配置，默认文
     * 案"您访问的网站由第三方提供"
     */
    private String webPageTipbarText;
}
