package com.dezhong.adx.rtb.manager.pdd.res.bean;

import lombok.Data;

import java.util.List;

@Data
public class PddAdmRes {
    /**
     * 标题
     */
    private String title;
    /**
     * 详细信息，子标题
     */
    private String desc;
    /**
     * 正文（主要用于微博博文）
     */
    private String text;
    /**
     * 图片 url
     */
    private List<String> image_url;
    /**
     * 视频 url
     */
    private String video_url;
    /**
     * 视频背景 url
     */
    private String video_background_url;
    /**
     * 图标 url
     */
    private String icon_url;
    /**
     * 按钮文案
     */
    private String button;
    /**
     * 品牌名称
     */
    private String brand;
    /**
     * 视频时长
     */
    private Integer duration;
    /**
     * 素材宽度
     */
    private Integer width;
    /**
     * 素材高度
     */
    private Integer height;
}
