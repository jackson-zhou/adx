package com.dezhong.adx.rtb.manager.kuaishou.res.bean;

import lombok.Data;

/**
 * @author by cjf on 2022/07/07.
 */
@Data
public class KuaiShouAdFullScreenVideoInfoBeanRes {
    /** 全屏视频 end card 的关闭开关, 关闭:true, 开启:false; false 的时候不下发 */
    private Boolean fullScreenEndCardSwitch;
    /** 全屏视频是否支持自动跳转落地页， 1 表示自动跳转，0 表示不跳转，和激励视频逻辑保持一致 */
    private Boolean showLandingPage;
}
