package com.dezhong.adx.rtb.controller.req;

import com.dezhong.adx.rtb.constant.enums.EventTypeEnum;
import lombok.Data;

/**
 * @author by cjf on 2021/04/11.
 */
@Data
public class ReportReq {

    /** 事件 */
    private EventTypeEnum event;
    /** 加密信息 */
    private String ext;
    /** 广告位id */
    private String s;
    /** DSP 回调地址 */
    private String redirect;
    /** 当前的时间戳,单位秒（Unix时间戳） */
    private String  ts;
    /** 当前的时间戳,单位毫秒（Unix时间戳13位） */
    private String  tss;
    /** 实际⼴告位的宽，单位为像素，物理像素 */
    private String  sw;
    /** 实际⼴告位的宽，单位为像素，物理像素 */
    private String  sh;
    /** 实际⼴告位的宽，单位为像素，逻辑像素 */
    private String  dsw;
    /** 实际⼴告位的宽，单位为像素，逻辑像素 */
    private String  dsh;
    /** 用户手指按下时的X坐标，广告位左上角为坐标原点 */
    private String  dx;
    /** 用户手指按下时的Y坐标，广告位左上角为坐标原点 */
    private String  dy;
    /** ⽤户⼿指抬起时 x 相对坐标(以⼴告位左上⾓作为原点的相对值)，物理像素 */
    private String  ux;
    /** ⽤户⼿指抬起时 y 屏幕坐标(以屏幕左上⾓作为原点的相对值)，物理像素 */
    private String  uy;
    /** 用户手指按下时的X坐标，广告位左上角为坐标原点 ，逻辑像素 */
    private String  ddx;
    /** 用户手指按下时的Y坐标，广告位左上角为坐标原点 ，逻辑像素 */
    private String  ddy;
    /** ⽤户⼿指抬起时 x 相对坐标(以⼴告位左上⾓作为原点的相对值) ，逻辑像素 */
    private String  dux;
    /** ⽤户⼿指抬起时 y 屏幕坐标(以屏幕左上⾓作为原点的相对值) ，逻辑像素 */
    private String  duy;
    /** ⽤户⼿指按下时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值) */
    private String  pdx;
    /** ⽤户⼿指按下时 y 屏幕坐标(以屏幕左上⾓作为原点的相对值) */
    private String  pdy;
    /** ⽤户⼿指抬起时 x 屏幕坐标(以屏幕左上⾓作为原点的相对值) */
    private String  pux;
    /** ⽤户⼿指抬起时 y 屏幕坐标 (以屏幕左上⾓作为原点的相对值) */
    private String  puy;
    /** 用户摇动点击时x轴加速度峰值。 Android端乘以100取整，iOS端乘以980取整。 */
    private String xma;
    /** 用户摇动点击时y轴加速度峰值。 Android端乘以100取整，iOS端乘以980取整。 */
    private String yma;
    /** 用户摇动点击时z轴加速度峰值。 Android端乘以100取整，iOS端乘以980取整。 */
    private String zma;
    /** 对比扭动前初始位置，扭动触发点击时的x轴扭动角度，为-180到180的整数。 */
    private String tux;
    /** 对比扭动前初始位置，扭动触发点击时的y轴扭动角度，为-180到180的整数。 */
    private String tuy;
    /** 对比扭动前初始位置，扭动触发点击时的z轴扭动角度，为-180到180的整数。 */
    private String tuz;
    /** 扭动触发点击时扭动的总时间（单位毫秒，保留整数）。 即最后一次监听到3个方向扭动角度均小于±5度，到点击触发的时间。  */
    private String tut;

    private String abi;
    private String ai;
    /** 价格 */
    private String ap;
    private String aii;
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
