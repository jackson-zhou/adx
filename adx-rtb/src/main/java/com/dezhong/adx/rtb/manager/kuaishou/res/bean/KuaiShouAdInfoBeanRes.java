package com.dezhong.adx.rtb.manager.kuaishou.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/5/23 19:22
 */
@Data
public class KuaiShouAdInfoBeanRes {
    /**
     * 广告基本信息
     */
    private KuaiShouAdBaseInfoBeanRes adBaseInfo;
    /**
     * 广告操作相关信息
     */
    private KuaiShouAdConversionInfoBeanRes adConversionInfo;
    /**
     * 广告素材信息
     */
    private KuaiShouAdMaterialInfoBeanRes adMaterialInfo;
    /**
     * app 下载类广告安全信息
     */
    private KuaiShouDownloadSafeInfoBeanRes downloadSafeInfo;
    /** 非下载类配置 */
    private KuaiShouUnDownloadConfBeanRes unDownloadConf;
    /**
     * 第三方监控信息
     */
    private List<KuaiShouAdTrackInfoBeanRes> adTrackInfo;
    /** 广告商品信息 */
    private KuaiShouProductItemInfoBeanRes dProductInfo;
    /** 激励视频的配置 */
    private KuaiShouAdRewardInfoBeanRes adRewardInfo;
    /** 全屏广告配置信息 */
    private KuaiShouAdFullScreenVideoInfoBeanRes fullScreenVideoInfo;
    /** 开屏广告配置信息 */
    private KuaiShouAdSplashInfoBeanRes adSplashInfo;
    /** 插屏广告配置信息 */
    private KuaiShouAdInsertScreenInfoBeanRes adinsertScreenInfo;
}
