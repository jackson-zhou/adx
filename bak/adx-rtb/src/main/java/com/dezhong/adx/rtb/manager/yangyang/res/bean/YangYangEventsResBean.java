package com.dezhong.adx.rtb.manager.yangyang.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/18
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YangYangEventsResBean {
    /*	是	曝光上报地址列表*/
    private List<String> ims;
    /*	是	点击上报地址列表*/
    private List<String> cls;
    /*	是	广告加载成功上报地址列表*/
    private List<String>  iml;
    /*	是	deepLink尝试调起上报地址列表*/
    private List<String> dlt;
    /*	是	deepLink成功调起上报地址列表*/
    private List<String> dls;
    /*	是	deepLink失败调起上报地址列表*/
    private List<String> dlf;
    /*	否	激活APP监播url(安装完成后直接启动APP并上报本地址列表)*/
    private List<String> aca;
    /*	否	app 已安装调起失败*/
    private List<String> acf;
    /*	否	apk文件下载开始追踪url数组*/
    private List<String> dws;
    /*	否	apk文件下载完成追踪url数组*/
    private List<String> dwc;
    /*	否	apk文件下载暂停追踪url数组*/
    private List<String> dwt;
    /*	否	apk文件下载继续追踪url数组*/
    private List<String> dwj;
    /*	否	apk文件删除下载追踪url数组*/
    private List<String> dwd;
    /*	否	apk文件开始安装追踪url数组*/
    private List<String> ins;
    /*	否	apk文件安装完成追踪url数组*/
    private List<String> inc;
    /*	否	广告关闭追踪url数组*/
    private List<String> adc;
    /*	否	视频开始播放追踪url数组*/
    private List<String> vds;
    /*	否	视频暂停播放追踪url数组*/
    private List<String> vde;
    /*	否	视频被暂停或被停止之后，主动 继续播放时上报url数组*/
    private List<String> vdg;
    /*	否	视频全屏播放追踪url数组*/
    private List<String> vda;
    /*	否	视频广告退出全屏时上报url数组*/
    private List<String> vdp;
    /*	否	视频播放过程中点击追踪url数组*/
    private List<String> vdc;
    /*	否	视频广告播放至指定进度上报url数组*/
    private List<String> vdd;
    /*	否	视频播放完成追踪url数组*/
    private List<String> vdw;
    /*	否	视频跳过播放追踪url数组*/
    private List<String> vdt;
    /*	否	视频静音追踪url数组*/
    private List<String> vdj;
    /*	否	视频取消静音追踪url数组*/
    private List<String> vdq;
    /*	否	视频播放0%追踪url数组*/
    private List<String> vdo;
    /*	否	视频播放1/4追踪url数组*/
    private List<String> vdf;
    /*	否	视频播放1/2追踪url数组*/
    private List<String> vdh;
    /*	否	视频播放3/4追踪url数组*/
    private List<String> vdz;
    /*	否	视频播放100%追踪url数组*/
    private List<String> vdb;
    /*	否	视频广告重播时上报url数组*/
    private List<String> vdr;
}
