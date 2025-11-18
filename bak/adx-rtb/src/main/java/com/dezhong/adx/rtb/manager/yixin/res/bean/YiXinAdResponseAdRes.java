package com.dezhong.adx.rtb.manager.yixin.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/4/20 18:38
 */
@Data
public class YiXinAdResponseAdRes {
    /**
     * 跟踪ID 此次请求此⼴告唯⼀ ⽤来跟踪反馈
     */
    private String trace_id;
    /**
     *⼴告类型 0：落地⻚⼴告；1：下载类型⼴告 10 Banner⼴告
     * 20 开屏⼴告 30 插屏⼴告 40 原⽣⼴告 50 视频⼴告
     */
    private Integer ad_type;
    /**
     * 2-内容 3-⼴告 4-VIP内容 当返回结果为内容时，不需要展示⼴告标
     */
    private Integer data_type;
    /**
     * ⼴告素材⽀持类型 1 图⽚ 2 图⽂ 3 ⽂字 4 视频 7 ⼤图 8 ⼩图 9
     * 多图
     */
    private Integer show_type;
    /**
     * 当⼴告被点击后，发⽣的交互 ⾏为类型 0 应⽤内打开 1 浏览器
     * 打开 2 直接下载 3 确认后下载 4 微信⼩程序调起
     */
    private Integer operation_type;
    /**
     * ⼴告action⽂本描述
     */
    private String action_description;
    /**
     * 点击链接 @5.2.4宏替换
     */
    private String clk;
    /**
     * deeplink 优先使⽤
     */
    private String deeplink;
    /**
     * 图⽚素材
     */
    private List<YiXinAdResponseImageRes> images;
    /**
     * 描述
     */
    private String content;
    /**
     * 标题
     */
    private String title;
    /**
     * 图标地址
     */
    private String icon;
    /**
     * 展示监控url @5.2.4宏替换
     */
    private List<String> imp_tracks;
    /**
     * 点击监控url @5.2.4宏替换
     */
    private List<String> click_tracks;
    /**
     * 视频地址
     */
    private String video_url;
    /**
     * 视频VAST XML
     */
    private String vastxml;
    /**
     * 视频时⻓(秒)
     */
    private Integer duration;
    /**
     * 视频播放后续上报地址 @5.2.4宏替换
     */
    private List<String> video_link;
    /**
     * 下载开始监测地址 @5.2.4宏替换
     */
    private List<String> dwst_tracks;
    /**
     * 下载完成监测地址 @5.2.4宏替换
     */
    private List<String> dwcp_tracks;
    /**
     * 安装监测地址 @5.2.4宏替换
     */
    private List<String> install_tracks;
    /**
     * 视频监测地址 @5.2.4宏替换
     */
    private List<YiXinAdResponseVideoTrackRes> video_tracks;
    /**
     * 曝光开始时间
     */
    private Long imp_start_time;
    /**
     * 曝光截⾄时间
     */
    private Long imp_end_time;
    /**
     * 曝光次数限制
     */
    private Integer imp_limit;
    /**
     * deeplink点击上报地址 @5.2.4宏替换
     */
    private List<String> dp_click_tracks;
    /**
     * deeplink唤起成功地址 @5.2.4宏替换
     */
    private List<String> dp_up_tracks;
    /**
     * deeplink因未安装应⽤导致调起失败的上报地址 @5.2.4宏替换
     */
    private List<String> dp_not_install_trackers;
    /**
     * deeplink 调起失败跟踪链接数组。当 deeplink 调起失败时返回此字段 @5.2.4宏替换
     */
    private List<String> dp_failed_trackers;
    /**
     * 微信⼩程序 ID(落地⻚为⼩程 序类型必填)
     */
    private String wake_id;
    /**
     * 落地⻚跳转到⼩程序⾥⾯的⻚ ⾯路径
     */
    private String wake_path;
    /**
     * ⼴告标识URL
     */
    private String ad_logo_url;
    /**
     * app下载链接 @5.2.4宏替换
     */
    private String app_download_url;
    /**
     * app名称
     */
    private String app_name;
    /**
     * app应⽤icon
     */
    private String app_icon_url;
    /**
     * app版本
     */
    private String app_version;
    /**
     * 应⽤下载包名
     */
    private String app_package_name;
    /**
     * 下载包⼤⼩
     */
    private Integer app_package_size;
    /**
     * 权限信息
     */
    private String permission_info;
    /**
     * 隐私政策
     */
    private String privacy_url;
    /**
     * 开发者名称
     */
    private String corporation_name;
    /**
     * 附加信息
     */
    private YiXinAdResponseExtraRes adResponseExtra;
    /**
     *⼴告加载成功上报地址
     */
    private List<String> load_tracks;
    /**
     * 强制播放时间(秒) ⼀般在激励视频中会有, 代表播放到这个时间后, 才会有激励成
     */
    private Integer force_duration;
    /**
     * 下载类⼴告 下载完成后 点击打开 APP 按钮 上报激活
     */
    private List<String> open_tracks;
    /**
     * 激励成功上报
     */
    private List<String> reward_success_tracks;
    /**
     *跳过⼴告上报地址
     */
    private List<String> skip_tracks;
    /**
     * ⼴告播放完毕⾃动进⼊应⽤上报地址
     */
    private List<String> enter_tracks;
}
