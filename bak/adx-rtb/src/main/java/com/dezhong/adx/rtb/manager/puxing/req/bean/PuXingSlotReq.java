package com.dezhong.adx.rtb.manager.puxing.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/27 18:49.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PuXingSlotReq {
    /**
     * 必填，广告位高度不可以为空
     */
    private Integer height;
    /**
     *
     */
    private Boolean https;
    /**
     * 是否支持https广告？默认不支持
     */
    private Boolean isHttps;
    /**
     * 视频类广告必填，视频广告位允许最大时⻓(s) Video:Y
     */
    private Integer maxDuration;
    /**
     * 非必填，强烈建议填写。广告位支持的物料类型 e.g. ：jpg,gif,png,mp4,webp,flv,swf,txt,icon,c。用英文逗号隔开。其中:txt 指文字链,icon指图文,c指富文本。纯图片素材请求可以等价设置mimes为img。如果不填写，视频类广告位默认为mp4，其余广告位类型为纯图片。建议填写全部可支持类型。
     */
    private String mimes;
    /**
     * 视频类广告必填，视频广告位允许最短时⻓(s) Video:Y
     */
    private Integer minDuration;
    /**
     * 非必填，广告展示位置,顶部:1;底部:2;信息流内:3;中部:4;全屏:5
     */
    private Integer pos;
    /**
     * 竞价必填，底价 单位：千次分。竞价⼴告时 必须填写，其他结算⽅式不⽤填写。
     */
    private Integer price;
    /**
     * 非必填，当前视频内容⻓度(单位秒,视频类广告位)
     */
    private Integer videoLength;
    /**
     * 非必填，当前视频支持的最大体积(单位KB)
     */
    private Integer videoLengthKb;
    /**
     * 非必填，当前视频的标题(视频类广告位)
     */
    private String videoTitle;
    /**
     * 必填，广告位宽度不可以为空
     */
    private Integer width;
}
