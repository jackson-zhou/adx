package com.dezhong.adx.rtb.manager.pdd.res.bean;

import lombok.Data;

import java.util.List;

@Data
public class PddBidRes {
    /**
     * 拼多多标识一次曝光机会的 id
     */
    private String id;
    /**
     * 对应 BidRequest.imp.id
     */
    private String impid;
    /**
     * 广告位标识 id
     */
    private String tagid;
    /**
     * template 对象 id
     */
    private String template_id;
    /**
     * 拼多多对本次曝光的出价，单位：分人民币/千次曝光
     */
    private Integer price;
    /**
     * 拼多多广告 id
     */
    private String pdd_adid;
    /**
     * 媒体广告平台系统内的广告 id
     */
    private String adid;
    /**
     * 竞价成功回调 url
     */
    private String nurl;
    /**
     * 曝光监测 url
     */
    private List<String> iurl;
    /**
     * 点击监测 url
     */
    private List<String> curl;
    /**
     * 落地页地址（content_type=2 时，为下载地址）
     */
    private String click_url;
    /**
     * 广告类型 附录 6.6 默认普通链接
     */
    private Integer content_type;
    /**
     * deeplink 地址
     */
    private String deeplink_url;
    /**
     * 推广的 app 名称，默认：拼多多
     */
    private String app_name;
    /**
     * 推广的 app 包名
     */
    private String app_bundle;
    /**
     * 广告素材信息 adm 对象
     */
    private PddAdmRes adm;
    /**
     * 扩展信息.json 字符串，媒体广告平台和拼多多约定
     */
    private String ext;
}
