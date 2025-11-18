package com.dezhong.adx.rtb.manager.ltmb.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2024/4/2 11:19.
 */
@Data
public class LtmbBidRes {
    /**
     * 唯一标识
     */
    private String id;
    /**
     * 请求中对应的 Imp 对象
     */
    private String impid;
    /**
     * 展示的出价(单位：
     * 分)， 为 0，表示无底价
     */
    private Integer price;
    /**
     * 标题
     */
    private String title;
    /**
     * 描述
     */
    private String desc;
    /**
     * logo 信息
     */
    private String logo;
    /**
     * icon 信息
     */
    private String icon;
    /**
     * 点击广告后的操作类型
     * 1：无动作
     * 2：打开页面
     * 3：下载
     * 4：广点通下载
     * 5：DEEPLINK
     */
    private Integer actionType;
    /**
     * 主图信息
     */
    private List<String> images;
    /**
     * 视频信息
     */
    private LtmbVideoRes video;
    /**
     * 应用信息， 下载类广告
     */
    private LtmbAppRes app;
    /**
     * 点击跳转 url 地址
     */
    private String clickurl;
    /**
     * 展现监控地址， 当广告展示的时候发送
     */
    private List<String> showMurls;
    /**
     * 关闭监控地址， 当广告关闭的时候发送
     */
    private List<String> closeMurls;
    /**
     * 获胜通知，媒体投放为竞价环境
     * 需替换成交价格(单位:分)，价格加密规则以平台为准。
     * price=${AUCTION PRICE!}
     */
    private String nurl;
    /**
     * 点击监控地址，  当广告被点击， 并且点击成功之后发送的时候发送
     */
    private List<String> clickMurls;
    /**
     * 打开 APP 或激活 APP
     * 上报
     */
    private List<String> openAppMurls;
    /**
     * 下载类广告开始下载时， 发送的 URL
     */
    private List<String> dstartMurls;
    /**
     * 下载类广告下载完成时， 发送的 URL
     */
    private List<String> dendMurls;
    /**
     * 下载类广告安装开始时，发送的 URL
     */
    private List<String> installMurls;
    /**
     * 下载类广告安装完成时，发送的 URL
     */
    private List<String> inendMurls;
    /**
     * 视频广告关闭监控
     */
    private List<String> videoCloseMurls;
    /**
     * 视频开始播放监控
     */
    private List<String> videoStartMurls;
    /**
     * 视频结束播放监控
     */
    private List<String> videoEndMurls;
    /**
     * 视频跳过播放监控
     */
    private List<String> videoSkipMurls;
    /**
     * deeplink 地址。
     * 当 actionType = 5 时该 地 址 生 效 ， deeplink 为空或者唤 醒 失 败 则 使 用 click_url 地址 跳
     * 转至落地页。
     */
    private String deeplink;
    /**
     * 当 deeplink 被调起时，需 get 发送该地址上报。如果需要调起的 app 不存在时，该
     * 链接不需要上报
     */
    private List<String> deeplinkSucc;
    /**
     * 当 deeplink_url 被调起失败时， 需 get 发送该地址上报。然后使用 webview
     * 打开 action_url
     */
    private List<String> deeplinkFail;
    /**
     * 事件触发 URL 列表，由客户端上报
     */
    private List<LtmbTrackingRes> tracking;
}
