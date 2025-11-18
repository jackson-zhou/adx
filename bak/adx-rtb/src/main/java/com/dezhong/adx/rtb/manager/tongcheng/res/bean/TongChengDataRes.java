package com.dezhong.adx.rtb.manager.tongcheng.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/2/6 20:00.
 */
@Data
public class TongChengDataRes {
    /**
     * 广告ID
     */
    private String adId;
    /**
     * 广告计费类型，如CPM
     */
    private String costType;
    /**
     * 合约ID
     */
    private String dealId;
    /**
     * 出价，单位分
     */
    private Float price;
    /**
     * 广告宽
     */
    private Integer width;
    /**
     * 广告高
     */
    private Integer height;
    /**
     * 图片或视频素材链接
     */
    private String imgUrl;
    /**
     * 素材类型：image 图片video 视频
     */
    private String materialType;
    /**
     * 视频广告时长 单位：秒
     */
    private Integer videoDuration;
    /**
     * 视频广告大小，单位：KB
     */
    private Integer videoSize;
    /**
     * 视频类型，如："mp4"
     */
    private String videoType;
    /**
     * 跳转链接
     */
    private String adJumpUrl;
    /**
     * 曝光上报链接
     */
    private List<String> impressionTrackUrls;
    /**
     * 点击上报链接，需进行宏替换
     */
    private List<String> clickTrackUrls;
    /**
     * DP唤醒上报链接，需进行宏替换
     */
    private List<String> deeplinkTrackUrls;
    /**
     * 开始下载监测地址
     */
    private List<String> startDownloadTrackUrls;
    /**
     * 下载完成监测地址
     */
    private List<String> finishDownloadTrackUrls;
    /**
     * 开始安装监测地址
     */
    private List<String> startInstallTrackUrls;
    /**
     * 安装完成监测地址
     */
    private List<String> finishInstallTrackUrls;
    /**
     * 竞价成功回调链接，需宏替换
     */
    private List<String> bidSuccessTrackUrls;
    /**
     * 竞价失败回调链接，需宏替换
     */
    private List<String> bidFailTrackUrls;
    /**
     * 是否进行宏替换
     */
    private Boolean macroReplace;
    /**
     * 广告宽占比
     */
    private Integer widthRatio;
    /**
     * 广告高占比
     */
    private Integer heightRatio;
    /**
     * 小程序原始ID
     */
    private String originalAppId;
    /**
     * 小程序ID
     */
    private String wxAppId;
    /**
     * 小程序跳转路径
     */
    private String appUpPath;
    /**
     * 跳转类型,1:H5,2:小程序,3:DP,4:下载
     */
    private Integer targetType;
    /**
     * 广告标题
     */
    private String title;
    /**
     * 下载链接
     */
    private String downloadUrl;
    /**
     * DP链接,华为静默安装场景下，deepLinkUrl格式为：hwpps://landingpage?cnt={content}&sig={sig}
     */
    private String deepLinkUrl;
    /**
     * DP包含的包名信息
     */
    private String schema;
    /**
     * 广告类型1开屏视频，2开屏图片，3横幅，4信息流
     */
    private Integer adType;
    /**
     * 素材缩略图链接
     */
    private String thumbUrl;
    /**
     * APP信息
     */
    private TongChengAppInfoRes appInfo;
    /**
     * 描述
     */
    private String description;
}
