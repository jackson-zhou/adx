package com.dezhong.adx.rtb.manager.liuyi.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/3/29 16:19.
 */
@Data
public class LiuYiAdInfoRes {
    /**
     * 物料ID
     */
    private String id;
    /**
     * 广告类型:
     */
    private String adType;
    /**
     * SPLASH(开屏),
     */
    private Integer gdtType;
    /**
     * BANNER(横幅),
     */
    private LiuYiMaterialRes material;
    /**
     * NATIVE(信息流)
     */
    private String interactionType;
    /**
     * 是否为广点通广告，
     */
    private String logo;
    /**
     * 是：1，不是：0，默认为0
     */
    private String clickUrl;
    /**
     * 广告素材
     */
    private String deeplink;
    /**
     * 交互类型:
     */
    private String bundle;
    /**
     * NO_ACTION(无动作),
     */
    private LiuYiDownloadInfoRes downloadInfo;
    /**
     * WEBVIEW_OPEN(WEBVIEW打开),
     */
    private List<String> impTrackers;
    /**
     * BROWSER_OPEN(浏览器打开),
     */
    private List<String> adCloseTrackers;
    /**
     * DIRECT_DOWNLOAD(直接下载),
     */
    private List<String> adSkipTrackers;
    /**
     * DEEPLINK(deepLink唤醒)
     */
    private List<String> clickTrackers;
    /**
     * 广告小图标
     */
    private List<String> consumeTrackers;
    /**
     * 落地页，交互类型为：
     */
    private List<String> deeplinkAttemptTrackers;
    /**
     * WEBVIEW_OPEN，
     */
    private List<String> deeplinkTrackers;
    /**
     * BROWSER_OPEN，
     */
    private List<String> deeplinkFailedTrackers;
    /**
     * DIRECT_DOWNLOAD 时直接使用clickUurl跳转
     */
    private List<String> downloadStartTrackers;
    /**
     * (注意：*如果有需要宏替换的，需要进行宏替换)
     */
    private List<String> downloadEndTrackers;
    /**
     * 交互类型为DEEPLINK，优先使用deeplink，如果deeplink失败，则使用clickUrl打开内部webView打开
     */
    private List<String> installStartTrackers;
    /**
     * app包名
     */
    private List<String> installTrackers;
    /**
     * 下载数据
     */
    private List<String> activeTrackers;
    /**
     * 曝光监播
     */
    private List<String> startVideoImpTrackers;
    /**
     * 关闭监播
     */
    private List<String> quarterVideoImpTrackers;
    /**
     * 跳过监播
     */
    private List<String> halfVideoImpTrackers;
    /**
     * 点击监播
     */
    private List<String> threeQuartersVideoImpTrackers;
    /**
     * 打开一个链接/下载链接需要多久。如，打开一个普通链接，或者打开一个下载链接到有数据流开始返回，耗费了多久，当返回此事件类型时，客户端在用户第一次打开此广告需要上报，在上报地址后面追加consume=耗费时间(毫秒)。
     */
    private List<String> completelyVideoImpTrackers;
    /**
     * deeplink尝试唤起APP监播
     */
    private List<String> pausedVideoImpTrackers;
}
