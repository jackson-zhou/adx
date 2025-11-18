package com.dezhong.adx.rtb.manager.jumai.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/1/6 16:16
 */
@Data
public class JuMaiExtendTrackingRes {
    /**
     * deeplink 唤起成功上报地址
     */
    private List<String> dktracking;
    /**
     * 下载开始上报地址
     */
    private List<String> dlstart;
    /**
     * 下载完成上报地址
     */
    private List<String> dlcomplete;
    /**
     * 安装开始上报地址
     */
    private List<String> istart;
    /**
     * 安装完成上报地址
     */
    private List<String> icomplete;
    /**
     * 激活上报地址
     */
    private List<String> activation;
}
