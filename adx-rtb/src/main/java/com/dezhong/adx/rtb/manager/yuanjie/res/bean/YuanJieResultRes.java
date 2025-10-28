package com.dezhong.adx.rtb.manager.yuanjie.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/3/2 16:20.
 */
@Data
public class YuanJieResultRes {
    /**
     * 标题（信息流专⽤）
     */
    private String title;
    /**
     * 描述（信息流专⽤）
     */
    private String description;
    /**
     * 落地⻚(点击地址)
     */
    private String ldp;
    /**
     * 交互类型，
     * 0:⽆交互; 1:打开⽹⻚; 2:下载应⽤;
     * 8:播放视频;9:DeepLink 唤醒;10:⼴点通下载
     * ;
     */
    private Integer ctype;
    /**
     * ⼴告图
     */
    private String img;
    /**
     *deeplink地址
     */
    private String deeplink;
    /**
     *展示上报地址列表
     */
    private List<String> displayReport;
    /**
     *点击上报地址列表
     */
    private List<String> clickReport;
    /**
     *开始下载上报地址列表
     */
    private List<String> dldb;
    /**
     *下载完成上报地址列表
     */
    private List<String> dlde;
    /**
     *开始安装上报地址列表
     */
    private List<String> insb;
    /**
     *安装完成上报地址列表
     */
    private List<String> inse;
    /**
     *激活app上报地址列表
     */
    private List<String> actived;
    /**
     *deeplink点击上报地址列表
     */
    private List<String> dpt;
    /**
     *呼起成功上报地址列表
     */
    private List<String> dps;
    /**
     *呼起失败上报地址列表
     */
    private List<String> dpf;
}
