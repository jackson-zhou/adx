package com.dezhong.adx.rtb.controller.dongqiudi.req.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
public class DongQiuDiVideoReqBean {

    /** 流量售卖位置，广告渲染图片所要求的宽度: 单位：像素 */
    private Integer w;
    /** 流量售卖位置，广告渲染图片所要求的高度: 单位：像素 */
    private Integer h;
    /** 视频类型，选项:( 1：原生视频，2：激励视频 ) */
    private Integer type;
    /** 视频播放的最小时长: 单位：秒 */
    private Integer minDuration;
    /** 视频播放的最大时长: 单位：秒 */
    private Integer maxDuration;
    /** 视频在流量售卖位中的位置，选项：（0：前贴，1：中贴，2：后贴） */
    private Integer startdelay;
    /** 视频在流量售卖位中的展示方式，选项：(1：在视频流中展示，2：在视频内容上悬浮展示) */
    private Integer linearity;
    /** 流量售卖位在设备屏幕上显示的位置编号，此处默认填写: 0 */
    private Integer pos;
    /** 默认填写: video/mp4 */
    private List<String> mimes;

}
