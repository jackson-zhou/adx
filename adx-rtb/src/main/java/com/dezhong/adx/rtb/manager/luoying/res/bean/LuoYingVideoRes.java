package com.dezhong.adx.rtb.manager.luoying.res.bean;

import lombok.Data;

/**
 * @author by szl on 2024/3/11 16:33.
 */
@Data
public class LuoYingVideoRes {
    /**
     * 视频地址
     */
    private String vurl;
    /**
     * 视频时长
     */
    private Integer vtime;
    /**
     * 视频类型
     * 0普通,1激励
     */
    private Integer vtype;
    /**
     * 推广ID
     */
    private Long capId;
    /**
     * 应用平均分
     */
    private Float rat;
    /**
     * 应用评价数
     */
    private Integer ratingCnt;
    /**
     * 应用图标
     */
    private String appIcon;
    /**
     * 应用名称
     */
    private String appname;
    /**
     * 推广应用包名
     */
    private String pack;
    /**
     * 视频相关上报
     */
    private LuoYingVideoTrackingRes videoTracking;
}
