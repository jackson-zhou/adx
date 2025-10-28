package com.dezhong.adx.rtb.manager.yiguang.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2023/10/10 18:16.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YiGuangImpRes {
    /**
     * 曝光 id
     */
    private String impid;
    /**
     * ⼴告位类型, 1:开屏，2:信息流，3:视频贴⽚，
     * 4:横幅，5:插屏，6: 激励视频，7:纯⽂字
     */
    private Integer adtype;
    /**
     * ⼴告返回创意类型标识，参⻅3.3。
     */
    private Integer creative_type;
    /**
     * ⼴告来源信息。
     */
    private String adsource;
    /**
     * 竞价价格，仅竞价类型⼴告位会返回，请联系
     * 运营开通，单位：
     */
    private Double price;
    /**
     * 竞价价格单位：0：分 1：元
     */
    private Integer priceUnit;
    /**
     * 上报竞价价格是否加密：0：否 1：是
     */
    private Integer winPriceIsEnc;
    /**
     * 上报竞价价格加密密钥
     */
    private String winPriceKey;
    /**
     * 竞价价格币种：默认 CNY 代表人民币
     */
    private String cur;
    /**
     * ⼴告图⽚数组,单图⽚⼴告位只有⼀张图⽚， 三图⼴告位有多张图⽚，富媒体⼴告位有多
     * 张图⽚
     */
    private List<YiGuangImageRes> images;
    /**
     * ⼴告视频数组
     */
    private List<YiGuangVideoRes> videos;
    /**
     * link 类型，1:落地⻅，2:资源下载，ios 设备
     * 取值只有 1，3:纯曝光⼴告(⽆落地页)，4:⼩
     * 程序⼴告，⼩程序返回参数在ext 中
     */
    private Integer action;
    /**
     * 是否为⼴点通的⼴告，0:不是，1:是。如果没
     * 有该字段表示⾮⼴点通⼴告
     */
    private Integer isgdt;
    /**
     * 竞价成功通知地址
     */
    private List<String> nurls;
//private String burl;
    /**
     * 竞价失败通知地址
     */
    private String lurl;
    /**
     * ⼴告落地页或资源下载地址(必须⽀持点击宏替换，参考 3.4)；如果为⼴点通⼴告，参考
     * 3.6 的相关处理逻辑
     */
    private String link;
    /**
     * ⼴告展现上报地址数组，上报链接会有多条。
     * 时间宏替换参考 3.5(可选⽀持)
     */
    private List<String> imptk;
    /**
     * ⼴告点击上报地址数组，上报链接会有多条。
     * 时间宏替换参考 3.5(可选⽀持)
     */
    private List<String> clicktk;
    /**
     * ⼴告竞价上报地址数组，上报链接会有多条。
     * 时间宏替换参考 3.5(可选⽀持)
     */
    private List<String> wintk;
    /**
     * 打底单图，预缓存素材未缓存时使⽤(富媒体
     * ⼴告可能会有该字段	预留配置字段，暂⽆
     * 返回值)。
     */
    private String base_img;
    /**
     * 富媒体遮罩效果图   (部分富媒体⼴告会有该
     * 字段，⽐如 Gallery)。
     */
    private String mask_img;
    /**
     * 富媒体可点击标语 (富媒体⼴告会有该字
     * 段)。
     */
    private String slogan;
    /**
     * 视频类型⼴告的图⽚占位图	(视频类⼴告和
     * 部分富媒体⼴告会有该字段)。
     */
//    private String video_image;
    /**
     * 视频类型⼴告播放地址	(视频类⼴告和部分富媒体⼴告会有该字
     *
     * 段)。
     */
//    private String vurl;
    /**
     * ⼴告展示时长，单位秒（如该字段和视频实际时⻅不⼀致，则取较
     */
//    private Integer duration;
    /**
     * 改此值，单位毫秒。（APP 可以根据此值，设
     * 置⼴告素材加载的等
     */
    private Integer render_timeout;
    /**
     * ⼴告图标(信息流⼴告和富媒体⼴告可能会有
     * 该字段)。
     */
    private String logo;
    /**
     * ⼴告标题(信息流⼴告⼀定会有该字段)。
     */
    private String title;
    /**
     * ⼴告描述(信息流⼴告可能会有该字段)。
     */
    private String desc;
    /**
     * 下发⼴告素材的唯⼀标识id
     */
    private String material_id;
    /**
     * deeplink 地址，针对 deeplink⼴告响应(可能没
     * 有该字段)。
     */
    private String deeplink;
    /**
     * deeplink 成功调起上报地址。有 deeplink 返回时，必须⽀持(可能没有该字段)
     */
    private List<String> deeplinktk;
    /**
     * 当 IOS 设备用户点击广告后， 优先使用
     * universal_link 链接唤起
     */
    private String universalLink;
    /**
     * 唤醒失败监测链接，客户端逐条汇报
     */
    private List<String> deeplinkfailtk;
    /**
     * deepLink APP 未安装
     */
    private List<String> deeplink_uninstall;
    /**
     * deeplink app 已安装
     */
    private List<String> deeplink_install;
    /**
     * deeplink 唤起尝试上报
     */
    private List<String> deeplink_try;
    /**
     * deeplink 点击上报 URLs
     */
    private List<String> deeplink_click;
    /**
     * 推⼴应⽤包名，下载类⼴告返回可能有该字段。
     */
//    private String package_name;
    /**
     * 推⼴应⽤名，下载类⼴告返回可能有该字段。
     */
//    private String app_name;
    /**
     * 视频开始播放上报地址数组，可选上报(可能为空)。
     */
    private List<String> starttk;
    /**
     * 视频播放 1/4 上报地址数组(可能为空)
     */
    private List<String> firsttk;
    /**
     * 视频播放⼀半上报地址数组，可选上报(可能为空)。
     */
    private List<String> midtk;
    /**
     * 视频播放 3/4 上报地址数组(可能为空)。
     */
    private List<String> thirdtk;
    /**
     * 视频播放结束上报地址数组，可选上报(可能为空)
     */
    private List<String> endtk;
    /**
     * 视频⼴告关闭上报地址数组，视频播放监测宏替换规则参 4.3(可选上报)。
     */
    private List<String> closetk;
    /**
     * 事件上报数组,上报链接会有多条，app 下载开始时上报,只针对安卓下载⼴告, 安卓必须
     * ⽀持
     */
    private List<String> downloadtk;
    /**
     * 事件上报数组,上报链接会有多条，app 下载完成时上报,只针对安卓下载⼴告, 安卓必须
     * ⽀持
     */
    private List<String> downloadedtk;
    /**
     * 事件上报数组,上报链接会有多条，app 安装开始时上报,只针对安卓下载⼴告, 安卓必须
     * ⽀持
     */
    private List<String> installtk;
    /**
     * 事件上报数组,上报链接会有多条，app 安装完成时上报,只针对安卓下载⼴告, 安卓必须
     * ⽀持
     */
    private List<String> installedtk;
    /**
     * 事件上报数组，富媒体动画样式/⾏为触发上报， 只针对富媒体⼴告
     */
    private List<String> actiontk;
    /**
     * 事件上报数组，富媒体⽤户向左晃动⼿机⾏
     * 为上报， 只针对富媒体⼴告
     */
    private List<String> shakelefttk;
    /**
     * 事件上报数组，富媒体⽤户向右晃动⼿机⾏
     * 为上报， 只针对富媒体⼴告
     */
    private List<String> shakerighttk;
    /**
     * 事件上报数组，富媒体⽤户向左滑动屏幕⾏
     * 为上报， 只针对富媒体⼴告
     */
    private List<String> swipelefttk;
    /**
     * 事件上报数组，富媒体⽤户向右滑动屏幕⾏
     * 为上报， 只针对富媒体⼴告
     */
    private List<String> swiperighttk;
    /**
     * 素材宽度
     */
    private Float width;
    /**
     * 素材高度
     */
    private Float height;
    /**
     * 下载类广告推荐填写，详见 DownloadApp 对
     * 象
     */
    private YiGuangDownloadAppRes downloadApp;
    /**
     * 广告响应中的扩展字段
     */
    private YiGuangExtRes ext;
}
