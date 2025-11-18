package com.adx.rtb.api.report.dto;

import com.adx.rtb.constant.enums.EventTypeEnum;
import lombok.Data;

/**
 * 事件上报请求
 * 迁移自旧代码的 ReportReq
 */
@Data
public class ReportRequest {
    /** 事件 */
    private EventTypeEnum event;
    /** 加密信息 */
    private String ext;
    /** 广告位id */
    private String s;
    /** DSP 回调地址 */
    private String redirect;
    /** 当前的时间戳,单位秒（Unix时间戳） */
    private String ts;
    /** 当前的时间戳,单位毫秒（Unix时间戳13位） */
    private String tss;
    /** 实际广告位的宽，单位为像素，物理像素 */
    private String sw;
    /** 实际广告位的高，单位为像素，物理像素 */
    private String sh;
    /** 实际广告位的宽，单位为像素，逻辑像素 */
    private String dsw;
    /** 实际广告位的高，单位为像素，逻辑像素 */
    private String dsh;
    /** 用户手指按下时的X坐标，广告位左上角为坐标原点 */
    private String dx;
    /** 用户手指按下时的Y坐标，广告位左上角为坐标原点 */
    private String dy;
    /** 用户手指抬起时 x 相对坐标(以广告位左上角作为原点的相对值)，物理像素 */
    private String ux;
    /** 用户手指抬起时 y 屏幕坐标(以屏幕左上角作为原点的相对值)，物理像素 */
    private String uy;
    /** 用户手指按下时的X坐标，广告位左上角为坐标原点，逻辑像素 */
    private String ddx;
    /** 用户手指按下时的Y坐标，广告位左上角为坐标原点，逻辑像素 */
    private String ddy;
    /** 用户手指抬起时 x 相对坐标(以广告位左上角作为原点的相对值)，逻辑像素 */
    private String dux;
    /** 用户手指抬起时 y 屏幕坐标(以屏幕左上角作为原点的相对值)，逻辑像素 */
    private String duy;
    /** 用户手指按下时 x 屏幕坐标(以屏幕左上角作为原点的相对值) */
    private String pdx;
    /** 用户手指按下时 y 屏幕坐标(以屏幕左上角作为原点的相对值) */
    private String pdy;
    /** 用户手指抬起时 x 屏幕坐标(以屏幕左上角作为原点的相对值) */
    private String pux;
    /** 用户手指抬起时 y 屏幕坐标 (以屏幕左上角作为原点的相对值) */
    private String puy;
    /** 价格 */
    private String ap;
    /** 美图专用的上报替换红 */
    private String mt_dp;
    /**
     * 0 - 常规触屏点击
     * 1 - 滑动点击
     * 2 - 摇一摇
     * 3 - 自定义手势
     * 5 - 扭一扭
     * 6 - 擦除
     */
    private String sld;
    private String domain;
}

