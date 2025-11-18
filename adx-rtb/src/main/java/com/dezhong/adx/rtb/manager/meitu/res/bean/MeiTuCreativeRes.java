package com.dezhong.adx.rtb.manager.meitu.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/1/9 11:33.
 */
@Data
public class MeiTuCreativeRes {
    /**
     * 广告标题
     */
    private String title;
    /**
     * 广告描述
     */
    private String description;
    /**
     * 广告来源
     */
    private String source;
    /**
     * 下载按钮文案
     */
    private String button_text;
    /**
     * 联系电话
     */
    private String phone_num;
    private MeiTuIconRes icon;
    private MeiTuImageRes image;
    /**
     * 图片列表
     */
    private List<String> image_list;
    private MeiTuVideoRes video;
    private MeiTuAppRes app;
    /**
     * 针对直达类广告，应用直达链接
     */
    private String deeplink_url;
    /**
     * 针对有落地页 URL 的广告，或备用落地页 URL
     */
    private String landing_url;
    private MeiTuMonitorRes monitor;
}
