package com.dezhong.adx.rtb.controller.alliance.res.bean;

import com.dezhong.adx.rtb.bean.bid.HeaderUrl;
import com.dezhong.adx.rtb.bean.bid.TrackingHeader;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by cjf on 2021/04/04.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AllianceBidResBean {

    // @formatter:off
    /** 唯一标识 */
    private String id;
    /** 请求中对应的 Imp 对象 id */
    private String impid;
    /** 展示的出价(单位：分) */
    private Integer price;
    /** 广告 ID */
    private String adid;
    /** 胜出通知地址 */
    private String nurl;
    /** 广告主域名 */
    private List<String> adomain;
    /** 创意编号 */
    private String crid;
    /** 如果出价从属与某个私有市场直接交易规则， 则指向竞价请求中该交易规则的deal.id */
    private String dealid;
    /** 标题 */
    private String title;
    /** 描述 */
    private String desc;
    /** icon信息 */
    private Image icon;
    /** 主图信息 */
    private List<Image> images;
    /** logo 信息  */
    private Logo logo;
    /** 视频信息 */
    private Video video;
    /** 应用信息，下载类广告 */
    private App app;
    /** 点击跳转url地址 */
    private String clickurl;
    /**
     * 点击跳转url地址，is_tracking_header = 1 时使用。跟 clickurl 区别在于需要客户端上报时候，设置我方返回请求头格式
     */
    private HeaderUrl clickurl_header;
    /** deeplink 地址 */
    private String deeplink;
    /** 是否是下载类：0-不是，1-是<br />（下载载类型广告即clickurl是否为app直接下载地址） */
    private Integer isdown;
    /** 是否Deeplink唤起⼴告：0-不是，1-是 */
    private Integer isdeep;
    /** 上报 URL 列表，必须由客户端上报 */
    private List<Track> tracking;
    /**上报 URL 列表，必须由客户端上报，跟 tracking 区别在于需要客户端上报时候，设置我方返回请求头格式 */
    private List<TrackingHeader> tracking_header;
    /** 是否使用tracking_header获取上报链接：0-不是，1-是 */
    private Integer is_tracking_header;
    /** 微信⼩程序路径 */
    private String mini_program_path;
    /** 微信⼩程序id */
    private String mini_program_id;
    /** 是否小程序唤起 0 - 不是，1 - 是 */
    private Integer ismin;
    /** 广告类型，1=纯文本类型，2=纯图片类型，3=图文类型，4=视频类型 */
    private Integer ad_type;
    /** 宏替换处理类型:<br />0 - 只处理通用宏替换<br />1- 还需要处理广点通宏替换 */
    private Integer macro;
    /** oppo 渠道编号 */
    private String oppoChannel;

    // @formatter:on

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Image {
        // @formatter:off
        /** 图片地址 */
        private String url;
        /** 图片宽 */
        private Integer w;
        /** 图片高 */
        private Integer h;
        /** 图片类型，例如：image/jpg */
        private String type;
        /** 图片大小，单位 kb */
        private Integer size;
        // @formatter:on

    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Logo {
        // @formatter:off
        /** Logo 图片地址 */
        private String url;
        /** Logo 来源描述 */
        private String source;
        // @formatter:on
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Video {
        // @formatter:off
        /** 视频地址 */
        private String url;
        /** 视频宽 */
        private Integer w;
        /** 视频高 */
        private Integer h;
        /** 视频类型，例如：video/mp4 */
        private String type;
        /** 视频大小，单位 kb */
        private Integer size;
        /** 视频长度，单位秒 */
        private Integer duration;
        // @formatter:on

    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class App {
        // @formatter:off
        /** 应用名称 */
        private String name;
        /** 应用图标 */
        private Image icon;
        /** 应用包名 */
        private String bundle;
        /** 应用大小，单位字节 */
        private Integer size;
        // @formatter:on

    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Track {
        // @formatter:off
        /** 事件类型 */
        private String event;
        /** 上报Url地址 */
        private List<String> urls;
        // @formatter:on
    }
}
