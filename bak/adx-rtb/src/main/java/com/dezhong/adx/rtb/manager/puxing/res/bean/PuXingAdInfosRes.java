package com.dezhong.adx.rtb.manager.puxing.res.bean;

import lombok.Data;

/**
 * @author by szl on 2023/3/27 19:00.
 */
@Data
public class PuXingAdInfosRes {
    /**
     * 广告位类型 0=打开网页, 1=点击下载, 2=deeplink
     */
    private Integer adAction;
    /**
     * ⼴告唯⼀标识
     */
    private String adUniqKey;
    /**
     * 上报需要User-Agent
     */
    private Boolean addUa;
    /**
     * app名字，下载⼴告才有
     */
    private String appName;
    /**
     * 点击地址 如果交互类型为下载，则为下载地址 如果为广点通广告，即为二次请求地址deeplink链接，如果该字段不为空，则优先调⽤该链接，否则⽆需调⽤
     */
    private String clickUrl;
    /**
     * deeplink链接，如果该字段不为空，则优先调⽤该链接，否则⽆需调⽤
     */
    private String deeplink;
    /**
     * 上报信息，事件中的url按顺序全部访问并进行宏替换：<br/> load 广告加载完成<br/> skip 广告跳过<br/> imp 曝光<br/> clk 点击<br/> open 打开落地页<br/> ds 下载开始<br/> dc 下载完成<br/> dFail 下载失败<br/> dPause 下载暂停<br/> dResume 下载继续<br/> dDel 下载删除<br/> iS 安装开始<br/> ic 安装完成<br/> iFail 安装失败<br/> adClose 广告关闭<br/> reduce 减少此类广告<br/> cache 广告缓存完成<br/> error 广告错误<br/> dpApp dp检测到应用已安装<br/> dpAppFail dp检测到应用未安装<br/> dpTry dp尝试<br/> dp dp成功<br/> dpFail dp失败<br/> active 打开应用<br/> activeFail 打开应用失败<br/> loadPlay 视频加载完成<br/> loadFailPlay 视频加载失败<br/> startPlay 视频开始播放<br/> failPlay 视频播放失败<br/> closePlay 视频关闭播放<br/> fullScreenPlay 视频全屏播放<br/> exitFullScreenPlay 视频退出全屏播放<br/> clkPlay 视频播放过程中点击<br/> stopPlay 视频暂停播放<br/> resumePlay 视频暂停后继续播放<br/> mutePlay 视频静音播放<br/> unMutePlay 视频取消静音播放<br/> completePlay 视频播放完成<br/> rePlay 视频重播<br/> skipPlay 视频跳过播放<br/> upScrollPlay 视频上滑<br/> downScrollPlay 视频下滑<br/> firstQuartilePlay 视频播放1/4<br/> midpointPlay 视频播放1/2<br/> thirdQuartilePlay 视频播放3/4<br/>返回值样例：'eventTracks': {'clk': ['url1','url2'],'dp': ['url1','url2'],……}<br/> 必要的宏替换链接： https://hpzjky18xi.feishu.cn/docx/Hsvmd0rhloKPTGxhWnUcFY7En9g
     */
    private PuXingEventTracksRes eventTracks;
    /**
     * Deeplink 退化类型，应用未安装时如何处理 0=浏览器打开, 1=下载应用
     */
    private Integer fallbackType;
    /**
     * 是否广点通 0=否 1=是
     */
    private Integer isGdt;
    /**
     * 是否宏替换 0=否 1=是
     */
    private Integer isMacro;
    /**
     * ⼴告落地页地址
     */
    private String landingUrl;
    private PuXingMaterialRes material;
    private PuXingVideoRes video;
    /**
     * app包名，下载⼴告才有(cpa⼴告该字段不为空)
     */
    private String packageName;
    /**
     * 千次曝光出价，单位为分
     */
    private Integer price;
    /**
     * 广告位类型 1=信息流, 2=开屏, 3=插屏, 4=横幅, 5=Banner, 6=视频类, 7=音频类
     */
    private Integer type;
}
