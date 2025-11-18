package com.dezhong.adx.rtb.manager.yiguang.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/10/10 18:14.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YiGuangExtRes {
    /**
     * [ ⼩程序⼴告返回字段] 移动应⽤(App) 的AppId，⾮⼩程序的 AppID
     */
    private String appId;
    /**
     * [⼩程序⼴告返回字段]⼩程序原始id
     */
    private String userName;
    /**
     * [⼩程序⼴告返回字段]拉起⼩程序页⾯的可
     * 带参路径，不填默认拉起⼩程序⾸页
     */
    private String Path;
    /**
     * [⼩程序⼴告返回字段]⼩程序版本，默认为 0
     * 正式版:0，测试版:1，体验版:2
     */
    private Integer miniprogramType;
    /**
     * 0(默认) - 全屏可点击，1 - 部分区域可点击
     */
    private Integer disable_fullscreen_click;
    /**
     * 0(默认) - 不展示点击按钮，1 - 展示点击按钮
     */
    private Integer show_click_label;
    /**
     * 是否使⽤摇⼀摇，0(默认) - 不使⽤，1 - 使⽤；
     */
    private Integer enable_device_shake;
}
