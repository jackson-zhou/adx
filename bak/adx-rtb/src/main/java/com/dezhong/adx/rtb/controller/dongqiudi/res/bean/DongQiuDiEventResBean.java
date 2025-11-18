package com.dezhong.adx.rtb.controller.dongqiudi.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DongQiuDiEventResBean {

    /** 曝光上报地址 */
    private List<String> els;
    /** 点击上报地址 */
    private List<String> cls;
    /** 开始下载上报地址 */
    private List<String> sdls;
    /** 下载结束上报地址 */
    private List<String> edls;
    /** 开始安装上报地址 */
    private List<String> sils;
    /** 安装完成上报地址 */
    private List<String> eils;
    /** 安装激活上报地址 */
    private List<String> ials;
    /** 开始播放上报地址 */
    private List<String> spls;
    /** 暂停播放上报地址 */
    private List<String> ppls;
    /** 恢复播放上报地址 */
    private List<String> gpls;
    /** 播放结束上报地址 */
    private List<String> epls;
    /** Deeplink 地址 */
    private List<String> dcls;
    /** 播放进度上报地址 */
    private List<String> fpls;
    /** 静音播放上报地址 */
    private List<String> mpls;
    /** 跳过视频上报地址 */
    private List<String> skls;
    /** 关闭视频上报地址 */
    private List<String> cpls;
}
