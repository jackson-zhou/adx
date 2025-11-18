package com.dezhong.adx.rtb.manager.jinyimu.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl Create on 2022/08/28 12:12
 */
@Data
public class JinYiMuAdmRes {
    /**
     * 图片广告素材地址,视频广告为播放之前的封面
     */
    private String imgurl;
    /**
     * 信息流第二张素材,视频广告为播放完成后的底面
     */
    private String imgurl_2;
    /**
     * 信息流第三张素材
     */
    private String imgurl_3;
    /**
     * 视频广告播放素材地址
     */
    private String videourl;
    /**
     * 视频时长，单位：秒
     */
    private Integer duration;
    /**
     * 物料宽
     */
    private Integer w;
    /**
     * 物料高
     */
    private Integer h;
    /**
     * 落地页地址，点击优先级低
     */
    private String ldp;
    /**
     * 下载地址，点击优先级高于ldp
     */
    private String downloadurl;
    /**
     * 唤醒链接，点击优先级高于ldp
     */
    private String deeplink;
    /**
     * iOS通用链接，点击优先级高于ldp
     */
    private String universallink;
    /**
     * 点击监测url列表
     */
    private List<String> clicktrackers;
    /**
     * 曝光监测url列表
     */
    private List<String> imptrackers;
    /**
     * 开始下载监测url列表
     */
    private List<String> startdownload;
    /**
     * 下载完成监测url列表
     */
    private List<String> finishdownload;
    /**
     * 开始安装监测url列表
     */
    private List<String> startinstall;
    /**
     * 安装完成监测url列表
     */
    private List<String> finishinstall;
    /**
     * 开始唤醒监测url列表
     */
    private List<String> deeplinkstarts;
    /**
     * 成功唤醒监测url列表
     */
    private List<String> deeplinktrackers;
    /**
     * 唤醒时应用已安装监控url列表,和bundle包名一起配合
     */
    private List<String> deeplinkinstalled;
    /**
     * 唤醒失败监测url列表
     */
    private List<String> deeplinkfails;
    /**
     * 播放事件监测
     * <p>
     * 参见附录X.1 Tracking Events
     */
    private JinYiMuTrackingEventsRes eventTrackers;
    /**
     * 信息流标题
     */
    private String title;
    /**
     * 信息流描述
     */
    private String desc;
    /**
     * 广告小图标
     */
    private String icon;
    /**
     * 激励视频播放完成后显示的endCard HTML页面，编码默认utf-8
     */
    private String endcardhtml;
    /**
     * 激励视频播放完成后显示的endCard URL网址，和endcardhtml只能有一个。
     */
    private String endcardurl;
    /**
     * 微信小程序原始id,小程序唤醒优先级高于下载
     */
    private String wxminiuser;
    /**
     * 微信小程序路径
     */
    private String wxminipath;
}
