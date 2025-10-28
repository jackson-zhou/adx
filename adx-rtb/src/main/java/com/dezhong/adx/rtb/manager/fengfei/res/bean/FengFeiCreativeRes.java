package com.dezhong.adx.rtb.manager.fengfei.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl Created on 2022/11/21 12:05.
 */
@Data
public class FengFeiCreativeRes {
    /**
     * 创意 ID
     */
    private String id;
    /**
     * 素材高
     */
    private Integer h;
    /**
     * 素材宽
     */
    private Integer w;
    /**
     * 图片素材数组
     */
    private List<String> imgs;
    /**
     * 落地页地址，可包含一次或多次 302 跳转
     */
    private String clickthrough;
    /**
     * 广告标题
     */
    private String title;
    /**
     * 主广告语
     */
    private String text;
    /**
     * 广告语补充说明（下载类素材 App 的汉字名等）
     */
    private String desc;
    /**
     * 0.普通下载(默认)；1.广点通下载(需要 APP 二次请求，详见附属说明 - 4.2 广点通下载交互)
     */
    private Integer daction;
    /**
     * app 素材下载地址或广点通下载的 APP 二次请求地址
     */
    private String durl;
    /**
     * 下载完成监测地址数组。
     */
    private List<String> dcurls;
    /**
     * app 素材 Android 包名、iOS 商店 ID(普通下载)
     */
    private String bundle;
    /**
     * app 名(下载类创意)
     */
    private String appname;
    /**
     * DeepLink 代码(唤醒类创意必填)
     */
    private String dplurl;
    /**
     * DeepLink 尝试唤起监测数组(唤醒类创意必填)
     */
    private List<String> dpturls;
    /**
     * DeepLink 唤起成功监测数组(唤醒类创意必填)
     */
    private List<String> dpsurls;
    /**
     * 安装完成上报监测数组
     */
    private List<String> installedurls;
    /**
     * 开始安装上报监测数组
     */
    private List<String> installstarturls;
    /**
     * 下载开始监测地址数组
     */
    private List<String> dsurls;
    /**
     * 下载类的 app 开发者名称
     */
    private String developerName;
    /**
     * 下载类 app 版本号
     */
    private String appVersion;
    /**
     * 下载类 app 隐私协议页面url
     */
    private String appPrivacyPolicyUrl;
    /**
     * 下载类 app 应用权限页面url
     */
    private String appPermissionUrl;
    /**
     * 下载类 应用权限描述列表 有appPermissionUrl 的时候开发者直接展示，如果只有appPermissions 需要开发者自行渲染展示
     */
    private List<FengFeiAppPermissionRes> appPermissions;
    /**
     * 下载类 app 应用 icon 地址
     */
    private String appIconUrl;
    /**
     * 广告点击交互类型；1.app（默认）; 2.WeChat Mini Program 微信小程序（需接入微信 SDK);
     */
    private Integer interactionType;
    /**
     * 小程序广告 interactionType=2 的时候才会返回该字段
     */
    private FengFeiWeChatMiniProgramRes weChatMiniProgram;
    /**
     * 视频素材 只有视频贴片、原生-视频的广告形式会填
     * 充该字段
     */
    private FengFeiVideoRes video;
}
