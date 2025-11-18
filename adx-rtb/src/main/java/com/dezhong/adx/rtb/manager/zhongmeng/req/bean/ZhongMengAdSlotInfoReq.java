package com.dezhong.adx.rtb.manager.zhongmeng.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/11/27 16:49.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ZhongMengAdSlotInfoReq {
    /**
     * 广告位支持的物料类型 e.g. jpg/gif/png/mp4/webp/flv/swf/txt/ico n/c
     * 其中:txt 指文字链,icon指图文,c指富文本纯图片素材请求可以等价设置mimes为
     * img
     */
    private String mimes;
    /**
     * 广告位长度
     */
    private Integer slotWidth;
    /**
     * 广告位宽度
     */
    private Integer slotHeight;
    /**
     * 视频广告位允许最短时长(s)
     */
    private Integer minDuration;
    /**
     * 视频广告位允许最大时长(s)
     */
    private Integer maxDuration;
    /**
     * 广告展示位置,顶部:1;底部:2;信息流内:3;
     * 中部:4;全屏:5
     */
    private Integer pos;
    /**
     * 当前视频的标题(视频类广告位)
     */
    private String videoTitle;
    /**
     * 当前视频内容长度(单位秒,视频类广告位)
     */
    private Integer videoLength;

}
