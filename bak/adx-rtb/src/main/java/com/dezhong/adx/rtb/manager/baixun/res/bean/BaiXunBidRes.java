package com.dezhong.adx.rtb.manager.baixun.res.bean;

import lombok.Data;

import java.util.List;

@Data
public class BaiXunBidRes {
    /**
     * 对应 BidRequest 中的 imp 的 id
     */
    private String impid;
    /**
     * 静态创意时必填，审核通过的创意 id
     */
    private String adid;
    /**
     * 出价，单位人民币分
     */
    private Integer price;
    /**
     * winnotice 地址
     */
    private String nurl;
    /**
     * 对 应 Banner 类 型 的广 告 响 应 。 banner 和
     * native_ad、video 只会存在其一
     */
    private BaiXunBannerAdRes banner;
    /**
     * 对 应 Native 类 型 的 广 告 响 应 。 banner 和
     * native_ad、video 只会存在其一
     */
    private BaiXunNativeAdRes native_ad;
    /**
     * 视频广告响应
     */
    private BaiXunVideoAdRes video;
    /**
     * 如果响应的素材是 app 下载，则包含 app 的相关信息
     */
    private BaiXunAppDataRes app;
    /**
     * 展现监测地址列表。若为视频广告，则展现监测地址为“视频完成播放”的监测地址
     */
    private List<String> imp;
    /**
     * 点击监测地址列表
     */
    private List<String> clk;
    /**
     * 点击行为 0-打开网页 1-下载 2-appstore
     */
    private Integer clickaction;
    /**
     * 点击落地页，如果是 app 下载，则为 app 下载地址。
     * 点击地址须优先使用 deeplink，landing 次之
     */
    private String landing;
    /**
     * 广告来源标识文字
     */
    private String source;
    /**
     * 广告来源标识的 logo 图片 url
     */
    private String sourcelogo;
    /**
     * deeplink 地址,如果媒体支持 deeplink。
     *
     * 点击地址须优先使用 deeplink，landing 次之
     */
    private String deeplink;
    /**
     * deeplink 唤醒成功上报地址
     */
    private List<String> deeplink_track;
    /**
     * deeplink 唤醒失败上报地址
     */
    private List<String> deeplink_fail_track;
    /**
     * deeplink 唤 起 失 败 返 回ActivityNotFoundException 异常，由此可判断唤起失败的原因是 app 未安装
     */
    private List<String> deeplink_app_not_installed_track;
    /**
     * 扩展信息
     */
    private String ext;
}
