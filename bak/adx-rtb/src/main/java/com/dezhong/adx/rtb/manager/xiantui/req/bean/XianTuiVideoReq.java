package com.dezhong.adx.rtb.manager.xiantui.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XianTuiVideoReq {
    /**
     * 视频广告位宽若该值被设置，广告物料宽度必
     * 须等于该值
     */
    private Integer w;
    /**
     *视频广告位高若该值被设置，广告物料高度必
     * 须等于该值
     */
    private Integer h;
    /**
     * 视频最短时长，单位：秒
     */
    private Integer minduration;
    /**
     * 视频最大时长，单位：秒
     */
    private Integer maxduration;
    /**
     * 支持的视频类型。
     * 主流的视频 mime 包括： video/x-ms-wmv video/x-flv
     * video/mp4
     */
    private List<String> mimes;
    /**
     * 视频广告开始播放的延时时间
     * > 0：Mid-Roll(值代表延时时间) 0：Pre-Roll
     * -1：GenericMid-Roll
     * -2：GenericPost-Roll
     */
    private Integer startdelay;
    /**
     * 指示视频广告在视频流中的播放位置
     * 1– Linear/In-Stream,在视频流中展现
     * – Non-Linear/Overlay,悬浮在视频内容上展现
     */
    private Integer linearity;
    /**
     * 允许的最小比特率，单位：Kbps
     */
    private Integer minbitrate;
    /**
     * 允许的最大比特率，单位：Kbps
     */
    private Integer maxbitrate;
    /**
     * 广告位类型参考 X.5 Slot Type
     */
    private Integer slottype;
}
