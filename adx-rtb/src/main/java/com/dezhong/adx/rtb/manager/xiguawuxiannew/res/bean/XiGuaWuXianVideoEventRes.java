package com.dezhong.adx.rtb.manager.xiguawuxiannew.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author zby  2023/2/1 11:04
 */
@Data
public class XiGuaWuXianVideoEventRes {
    /**
     * 开始播放
     * 打点上报url遇到多条请逐条上报，下面上报地址的同理
     */
    private List<String> start_play;

    /**
     * 	素材至少播放了25%
     */
    private List<String> pay_25;

    /**
     *  素材至少播放了50%
     */
    private List<String> pay_50;
    /**
     * 素材至少播放了75%
     */
    private List<String> pay_75;

    /**
     * 	素材以正常速度播放完毕
     */
    private List<String> pay_100;


    /**
     * 	“跳过播放”监测上报
     */
    private List<String> skiptrack;

}
