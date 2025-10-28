package com.dezhong.adx.rtb.controller.hupu.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by cjf on 2022/01/11.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HuPuBidExtBeanRes {

    /** 曝光监测URL，可以有多个注意是json数组 */
    private List<String> pm;
    /** 点击监测URL，可以有多个注意是json数组。如需点击坐标上报，可以在监测链接中拼上宏坐标 */
    private List<String> cm;
    /** 可选字段，视频播放开始监测URL，视频广告播放开始时触发，可以有多个注意是json数组 */
    private List<String> sm;
    /** 可选字段，视频播放完成监测URL，视频广告播放结束后触发，可以有多个注意是json数组 */
    private List<String> em;
    /** 可选字段，视频播放中止，播放退出等情况(非播放100%)监测URL，一系列监测地址，可以有多个注意是json数组 。 */
    private List<String> vm;
    /** 可选字段，视频播放过程中（如播放至 25%,50%等）监测URL，指定时间点发送的一系列监测地址，可以有多个注意是json数组 */
    private List<HuPuTmExtBeanRes> tm;
    /** 可选字段，dp不空时，点击跳转成功发送的一系列检测地址，可以有多个注意是json数组 */
    private List<String> lm;
    /** deeplink地址。目前只移动APP，dp跳转失败会使用lp进行跳转 */
    private List<String> dp;
    /** icon地址。 */
    private String icon_url;
    /** 如果是下载包，则此内容存放下载包信息 */
    private HuPuPkdExtBeanRes pkd;
    /** 电话号码请求地址（使用前请联系hupu产品） */
    private String connecturl;

}
