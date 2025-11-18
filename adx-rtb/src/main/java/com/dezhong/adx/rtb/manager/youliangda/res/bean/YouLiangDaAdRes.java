package com.dezhong.adx.rtb.manager.youliangda.res.bean;

import lombok.Data;

import java.util.List;

@Data
public class YouLiangDaAdRes {
    /**
     * ⼴告标题
     */
    private String title;
    /**
     * ⼴告描述
     */
    private String desc;
    /**
     * “⼴告”⼆字标识图标地址
     */
    private String logoUrl;
    /**
     * ⼴告图标地址
     */
    private String iconUrl;
    /**
     * ⼴告图⽚素材地址列表
     */
    private List<String> images;
    /**
     * 落地⻚地址，可能是下载链接或⻚⾯地址可根据actionType进⾏判断
     */
    private String ldpUrl;
    /**
     * deepLink地址，优先通过此链接唤醒应⽤唤醒失败或为空则调⽤ldpUrl
     */
    private String deepLink;
    /**
     * ⼴告的应⽤名称
     */
    private String appName;
    /**
     * ⼴告的应⽤包名
     */
    private String packageName;
    /**
     * ⼆次点击判断
     * 1：⼴点通⼴告，其它：⽆需处理
     */
    private Integer appendClick;
    /**
     * 点击⾏为类型
     * 1：下载 2：⻚⾯跳转
     */
    private Integer actionType;
    /**
     * ⼴告素材类型
     * 1：视频⼴告 2：图⽂⼴告
     */
    private Integer materialType;
    /**
     * ⼴告跟踪列表，⽤于上报⼴告⾏为
     */
    private List<YouLiangDaTrackRes> trackList;
    /**
     * 视频⼴告对象
     */
    private YouLiangDaVideoRes video;
    /**
     * 价格
     */
    private Double price;
}
