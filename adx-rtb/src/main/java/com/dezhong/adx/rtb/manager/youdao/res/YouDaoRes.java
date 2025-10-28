package com.dezhong.adx.rtb.manager.youdao.res;

import com.dezhong.adx.rtb.manager.youdao.res.bean.YouDaoDownloadAppInfoResBean;
import com.dezhong.adx.rtb.manager.youdao.res.bean.YouDaoImageInfoResBean;
import com.dezhong.adx.rtb.manager.youdao.res.bean.YouDaoPlaytrackersResBean;
import com.dezhong.adx.rtb.manager.youdao.res.bean.YouDaoWxMiniProgramResBean;
import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/11/13.
 */
@Data
public class YouDaoRes {
    /** 广告 id */
    private Long creativeid;
    /** 点击链接 */
    private String clk;
    /** 点击跟踪链接数组，PC    端对接广告位客户端只需要获取clktrackers 里的第一条链接进行上报即可。 */
    private List<String> clktrackers;
    /** 展示跟踪链接数组 */
    private List<String> imptracker;
    /** URI schemes 形式的 deep link 链接。如果广告商设置了此URL 将会返回。 */
    private String deeplink;
    /** deep link 点击跟踪链接数组。当返回 deeplink 字段时返回 此字段。 */
    private List<String> dptrackers;
    /** 因未安装应用导致调起失败的上报地址 */
    private String dpNotInstallTrackers;
    /** deep Link 调起成功的上报地址 */
    private String dpSuccessTrackers;
    private List<String> dpSuccessTrackersList;
    /** deep link 调起失败跟踪链接数组。当 deeplink 调起失败时返回此字段 */
    private String dpFailedTrackers;
    private List<String> dpFailedTrackersList;
    /** 广告类型，0：落地页广告；1：下载类型广告 */
    private Integer ydAdType;
    /** 广告样式名称 */
    private String styleName;
    private String iconimage;
    private String mainimage;
    private String mainimage1;
    private String mainimage2;
    private String mainimage3;
    private String text;
    private String title;
    /** 当广告类型为下载类型时，并且 appName 不为空时，会返回此字段。该字段会将样式中的同名字段覆盖 */
    private String appName;
    /** 当广告类型为下载类型时，并且 packageName 不为空时，会返回此字段。该字段会将样式中的同名字段覆盖 */
    private String packageName;
    /** 用户点击下载广告后下载 APP 的打点上报地址 */
    private String apkDownloadTrackers;
    private List<String> apkDownloadTrackersList;
    /** 用户点击安装并完成安装的打点上报地址 */
    private String apkInstallTrackers;
    private List<String> apkInstallTrackersList;
    /** 用户开始下载 APP 的打点上报地址 */
    private String apkStartDownloadTrackers;
    private List<String> apkStartDownloadTrackersList;
    /** 用户开始安装 APP 的打点上报地址 */
    private String apkStartInstallTrackers;
    private List<String> apkStartInstallTrackersList;
    /** 将要下载的应用相关信息 */
    private YouDaoDownloadAppInfoResBean downloadAppInfo;
    /** 效果广告出价（单位：分） */
    private Double ecpm;
    /** 微信小程序跳转相关信息 */
    private YouDaoWxMiniProgramResBean wxMiniProgram;
    /** 尝试吊起微信小程序，用户点击微信小程序广告后，尝试调
     用 WxMiniProgram.path 时上报至此链接； */
    private List<String> wxTrackers;
    /** 微信小程序吊起成功时上报至此链接 */
    private List<String> wxSuccessTrackers;
    /** 微信小程序吊起失败时上报至此链接 */
    private List<String> wxFailedTrackers;
    /** 竞胜上报链接，该字段支持的宏定义见下文展示上报说明，
     由 exchange 做替换 */
    private String winNotice;
    /** 广告包含的图标类图片的宽高信息，一个广告最多只有一个
     icon 图片及其宽高，需在有道侧配置后，对应广告位方可下
     发该信息 */
    private YouDaoImageInfoResBean icon;
    /** 广告包含的主图类图片的宽高信息集合，包含主图、视频封
     面图等，多个主图图片将提供多个宽高信息，以图片 URL
     逐一区分，需在有道侧配置后，对应广告位方可下发该信息 */
    private YouDaoImageInfoResBean images;



    /** 广告视频地址。*/
    private String videourl;
    /** 客户端是否预先加载广告视频。*/
    private Boolean prefetch;
    /** 视频播放完成后显示的 endCard HTML 页面。*/
    private String endcardhtml;
    /** 视频的宽度，单位 px*/
    private Integer videowidth;
    /** 视频的高度，单位 px*/
    private Integer videoheight;
    /** 视频时长，格式为 HH:mm:ss.SSS, 如 00:02:30.000, 表示时长为 2分 30 秒*/
    private String videoduration;
    /** 视频文件大小，单位 byte*/
    private Long videosize;
    /** 服务器激励回调上报 URL。此字段只有在使用服务器激励回调时会返回。*/
    private List<String> callbackTrackers;
    /** 广告视频加载成功追踪 URL。*/
    private List<String> videoloaded;
    /** 播放视频错误追踪 URL。*/
    private List<String> error;
    /** 播放事件追踪 URL。*/
    private YouDaoPlaytrackersResBean playtrackers;
}
