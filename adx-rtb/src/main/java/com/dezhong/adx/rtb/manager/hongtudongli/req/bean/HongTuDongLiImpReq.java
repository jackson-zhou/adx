package com.dezhong.adx.rtb.manager.hongtudongli.req.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2022/11/22 17:52.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HongTuDongLiImpReq {
    /**
     * 展示 id，唯一标识一个展示
     */
    private String id;
    /**
     * 广告位 id，在媒体系统中唯一标识一个广告位。我方提供。
     */
    private String tagid;
    /**
     * 底价，单位：千次分（人民币）。竞价广告时
     * 必须。
     */
    private Double bidfloor;
    /**
     * 原生广告对象，返回素材为图片地址、文字标 题等元素，当前信息流、开屏、横幅都在此字
     * 段填写。
     */
    @JSONField(name = "native")
    private HongTuDongLiNativeReq nativex;
    /**
     * 视频广告，返回素材为 VAST 片段或者video对
     * 象
     */
    private HongTuDongLiVideoReq video;
    /**
     * 是否支持deeplink，true 表示支持
     */
    private Boolean isdeeplink;
    /**
     * 是否支持下载广告，true 表示支持
     */
    private Boolean isdownload;
    /**
     * iOS 流量使用，只在 isdeeplink 传 true 时有效，iOS 请求如需返回universal link url，传true，否则不传。注意不要传递字符串形式。
     */
    private Boolean isul;
    /**
     * 要求创意中只包含 https（曝光监测、点击、素材 url 等均为 https）的值为1，其他情况返回
     * http 的创意
     */
    private Integer secure;
}
