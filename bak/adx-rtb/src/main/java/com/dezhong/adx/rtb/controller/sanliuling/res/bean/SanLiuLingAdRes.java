package com.dezhong.adx.rtb.controller.sanliuling.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl
 * @date 2022/3/23 10:45
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SanLiuLingAdRes {
    /**
     * 广告序号
     */
    private Integer id;
    /**
     * 竞价价格，单位：分（人民币）
     */
    private Double price;
    /**
     * 广告唯一 ID
     */
    private String creativeId;
    /**
     * urlencode 之后的标题信息
     */
    private String title;
    /**
     * urlencode 之后的描述信息
     */
    private String desc;
    /**
     * 广告链接地址或者是 app 下载地址
     */
    private String link;
    /**
     * 广告链接点击后的回调地址数组，里面的地址需全部调用，包含宏替换
     */
    private List<String> clickTrackUrls;
    /**
     * 广告展示后的回调地址，里面的地址需全部调用，包含宏替换
     */
    private List<String> impTrackUrls;
    /**
     * 广告位宽度
     */
    private Integer adWidth;
    /**
     * 广告位⾼高度
     */
    private Integer adHeight;
    /**
     * 表示广告的展示类型。1.原生图文广告2.banner 广告 3.开屏广告 4.插屏广告 5.原生视频广告 6. 激励视频广告 7.html 广告 9.
     * 其他广告
     */
    private Integer adType;
    /**
     * 表示是否是下载类广告。1.下载类 0.非下载类 2.访问后下载
     */
    private Integer downloadAd;
    /**
     * 表示广告来源。urlEncode 之后的字符串串。
     * 广告主填写该字段，则填充为广告主填写的字段，否则为默认值"adget"，
     */
    private String source;
    /**
     * nativeAd_type: 当 adType=1 时，该字段有值。1.small（小图）2.big（大图）3.group
     * （组图）9. 其他
     */
    private Integer nativeAdType;
    /**
     * 广告图片信息
     */
    private List<SanLiuLingImageRes> imgs;
    /**
     * app 相关信息
     */
    private SanLiuLingAppRes appInfo;
    /**
     * 视频信息
     */
    private SanLiuLingVideoRes video;
    /**
     * 广告图标地址，广告主或平台对应的广告标识
     * icon
     */
    private String adIcon;
    /**
     * 广告物料的 icon 信息，激励视频中广告素材的 icon 信息或者 app 广告的 icon 信息
     * （原）
     */
    private String matterIcon;
    /**
     * 为 400 电话的接口请求地址，点击拨
     * 打电话可跳转到 400 电话接口请求地
     * 址，并返回一个可拨打的商业贴的 400
     * 电话，如果接口未返回则拨打打底固定电话，详见：2.1.8，拨打电话样式
     */
    private String actionurl;
    /**
     * 打底固定电话
     */
    private String phone_no;
    /**
     * 当时 adType = 7 时必填
     * html 代码类型 1 script 标签，2 meta 标签
     */
    private Integer htmltype;
    /**
     * html 代码段，adType = 7 时必填， 需要使
     * 用 webview 渲染
     */
    private String admhtml;
}
