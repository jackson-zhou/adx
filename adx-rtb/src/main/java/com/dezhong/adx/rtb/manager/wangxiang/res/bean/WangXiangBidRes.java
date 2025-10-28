package com.dezhong.adx.rtb.manager.wangxiang.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/12/28 18:12.
 */
@Data
public class WangXiangBidRes {
    /**
     * DSP对该次出价分配的ID
     */
    private String id;
    /**
     * 对应BidRequest.Imp.id
     */
    private String impid;
    /**
     * DSP出价，单位是分/千次曝光，即CPM
     */
    private Float price;
    /**
     * 曝光通知Url（对接旺翔协议的上游必填，媒体请使用impmonurl字段）
     */
    private String nurl;
    /**
     * 赢价通知Url.告知旺翔赢得bid，并通过宏替换${AUCTION_PRICE}提供二价。非竞价广告无此字段返回。此字段返回务必上报。
     * 对接旺翔协议有此字段。
     */
    private List<String> wurl;
    /**
     * 代码html或xml，不支持Native，示例：
     * < a href= "%%CLICK_URL%%\" target=\"_blank\">< img border=\"0\" width=\"640\" height=\"100\" src=\"http://m.kejet.net/ms/17822/d01523338.png\" alt=\"\"/></ a>
     */
    private String adm;
    /**
     * 广告主ID
     */
    private String adid;
    /**
     * 创意ID
     */
    private String crid;
    /**
     * 素材，多个素材用|隔开
     */
    private String adurl;
    /**
     * 素材宽
     */
    private Integer w;
    /**
     * 素材高
     */
    private Integer h;
    /**
     * 曝光通知URL
     */
    private List<String> impmonurl;
    /**
     * 点击监测URL
     */
    private List<String> clkmonurl;
    /**
     * 点击跳转地址，落地页
     */
    private String clkurl;
    /**
     * 视频文件大小，单位byte
     */
    private Long videosize;
    /**
     * 视频时长秒
     */
    private Integer videoduration;
    /**
     * 广告标题
     */
    private String title;
    /**
     * 广告主名称
     */
    private String source;
    /**
     * download_ad为0时，返回的应用下载链接
     */
    private String download_url;
    /**
     * 是否下载类广告，0下载类； 1 非下载类
     */
    private Integer download_ad;
    /**
     * 是否二次下载，0否，1是
     */
    private Integer download_two;
    /**
     * 广告描述，中文为UTF-8编码
     */
    private String description;
    /**
     * 应用直达落地页地址， 当投放deeplink类型广告时,必填
     */
    private String deeplink;
    /**
     * deeplink吊起成功监测链接。deeplink存在此项务必上报，并进行宏替换
     */
    private List<String> durl;
    /**
     * 包名，安卓场景投放deeplink类型广告时,必填
     */
    private String packagename;
    /**
     * scheme IOS场景投放deeplink类型广告时,必填
     */
    private String scheme;
    /**
     * 创意所属行业，见附件
     */
    private Integer category;
    /**
     * iconurl地址
     */
    private String iconurl;
    /**
     * 视频类型，1=视频；2=激励视频
     */
    private Integer videotype;
    /**
     * 视频封面图片url
     */
    private String coverurl;
    /**
     * 视频播放完后展示的图片地址
     */
    private String endcardurl;
    /**
     * 扩展字段
     */
    private WangXiangBidExtRes ext;
}
