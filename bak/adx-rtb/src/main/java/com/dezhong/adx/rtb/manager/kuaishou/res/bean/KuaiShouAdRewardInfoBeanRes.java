package com.dezhong.adx.rtb.manager.kuaishou.res.bean;

import lombok.Data;

/**
 * @author by cjf on 2022/07/07.
 */
@Data
public class KuaiShouAdRewardInfoBeanRes {
    /** 关闭/跳过按钮展示时间,单位:s */
    private Long skipShowTime;
    /** 激励任务时长 */
    private Long rewardTime;
    /** 点击跳过时，进入视频结束页或广告落地页（非下载的落地页/下载的自拼落地页），0 表示不跳转，1 表示跳转，默认为 0 */
    private Long showLandingPage;
    /** 新推荐广告(adStyle = 15 )的开关,只有激励视频有这个字段 */
    private Boolean recommendAggregateSwitch;
    /** 激励视频 end card 的关闭开关, 关闭:true, 开启:false; false 的时候不下发 */
    private Boolean rewardVideoEndCardSwitch;
}
