package com.dezhong.adx.rtb.manager.szyd.res.bean;

import lombok.Data;

/**
 * @author by szl on 2024/1/3 10:13.
 */
@Data
public class SZYDBidRes {
    /**
     * ⽤于记录⽇志或⾏为追踪
     */
    private String id;
    /**
     * ⽣成的素材校验 id
     */
    private String adid;
    /**
     * 对应请求中的 imp 的 id
     */
    private String impid;
    /**
     * 实际出价。如果是RTB，则必填，否则请忽略
     */
    private Integer price;
    /**
     * 统计上报地址，查看 Tracking 对象
     */
    private SZYDTrackingRes tracking;
    /**
     * ⼴告动作类型：1 代表点击跳转，2 代表唤醒，3代表下载
     */
    private Integer action;
    /**
     * deeplink 对应的吊起链接或 App 的下载链接
     */
    private String target_url;
    /**
     * 落地⻚的 H5 链接
     */
    private String landing_url;
    /**
     * ⼴告素材，查看 Adm 对象
     */
    private SZYDAdmRes adm;
    /**
     * 下载相关，可选值：0 正常下载类型，1 ⼴点通
     */
    private Integer protocol_type;
    /**
     * 下载相关，应⽤名
     */
    private String app_name;
    /**
     * 下载相关，应⽤品牌名
     */
    private String brand_name;
    /**
     * 下载相关，应⽤包名
     */
    private String package_name;
    /**
     * 下载相关，应⽤⼤⼩
     */
    private Integer app_size;
    /**
     * 下载相关，应⽤版本
     */
    private String app_version;
    /**
     * 下载相关，应⽤开发者
     */
    private String developer;
    /**
     * 下载相关，隐私协议
     */
    private String privacy_url;
    /**
     * 下载相关，⽤⼾权限
     */
    private String permission_url;
}
