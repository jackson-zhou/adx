package com.dezhong.adx.rtb.manager.youxuan.req.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl Create on 2022/10/07 14:46
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouXuanImpReq {
    /**
     * 展示 id，唯一标识一个展示；由媒体侧生成，
     * 请确保全局唯一。
     */
    private String id;
    /**
     * 广告位 id，在媒体系统中唯一标识一个广告位。（确保与对接平台上登记的广告位id保持
     * 一致，否则无法返回广告），优选智联提供。
     */
    private String tagid;
    /**
     * 底价，单位：千次分（人民币）。竞价广告时
     * 必须。其他结算方式不用填写。
     */
    private Double bidfloor;
    /**
     * Banner 广告对象，这种形式返回素材为html+JS。若不支持html，可在native对象填充值，具体参考native的layout值说明，目前均在
     * native对象填写。
     */
    private YouXuanBannerReq banner;
    /**
     * 原生广告对象，返回素材为图片地址、文字标
     * 题等元素
     */
    @JSONField(name = "native")
    private YouXuanNativeReq nativex;
    /**
     * 视频广告，返回素材为 VAST 片段或者video对
     * 象
     */
    private YouXuanVideoReq video;
    /**
     * 是否支持deeplink，true 表示返回deeplink
     * url,false 则不返回。
     */
    private Boolean isdeeplink;
    /**
     * 是否支持下载广告，true 表示支持，有可能需
     * 要对监测链接进行宏替换。
     */
    private Boolean isdownload;
    /**
     * iOS 流量使用，只在 isdeeplink 传 true 时有效，iOS 请求如需返回universal link url，传 true，否则不传。注意不要传递字符串形式。
     */
    private Boolean isul;
    /**
     * 要求创意中只包含 https（曝光监测、点击、素材 url 等均为 https）的值为1，其他情况返回
     * http 的创意
     */
    private Integer secure;
    /**
     * 私有交易信息
     */
    private YouXuanPmpReq pmp;
}
