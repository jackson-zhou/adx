package com.dezhong.adx.rtb.manager.kuaishou.res.bean;

import lombok.Data;

/**
 * @author Szl
 * @date 2022/5/23 18:54
 */
@Data
public class KuaiShouAdConversionInfoBeanRes {
    /**
     * 广告 h5 链接 针对h5 落地页广告
     */
    private String h5Url;
    /**
     * 广告 app 下载链接 针对
     * app 下载类广告
     */
    private String appDownloadUrl;
    /**
     * 广告 deeplink 链接，针对deeplink 广告。如果此字段不为空，则优先使用此字段进行 deeplink 处理，否则根据 adOperationType 决定使用 h5Url 或者appDownloadUrl。
     */
    private String deeplinkUrl;
    /** 应用商店直投 url schema 没有表示没有直投 */
    private String marketUrl;
    /** 快手 app 下载中间自拼落地页 */
    private String kwaiLandingPageUrl;
}
