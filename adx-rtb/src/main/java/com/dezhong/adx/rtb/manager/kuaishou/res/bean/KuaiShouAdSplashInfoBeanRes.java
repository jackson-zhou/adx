package com.dezhong.adx.rtb.manager.kuaishou.res.bean;

import lombok.Data;

/**
 * @author by cjf on 2022/07/07.
 */
@Data
public class KuaiShouAdSplashInfoBeanRes {

    /** 关闭/跳过按钮展示时间,单位:s */
    private Integer skipShowTime;
    /** 图片展示时间, n 秒后自动关闭广告, 默认 5s */
    private Integer imageDisplaySecond;
    /** 视频展示时间, n 秒后自动关闭广告,默认5s */
    private Integer videoDisplaySecond;
    /** 跳过按钮的样式， 值如下, 默认值为 0 0.椭圆-大 1.椭圆-小 2.圆形-大 3.圆形-小 */
    private Integer skipType;

}










