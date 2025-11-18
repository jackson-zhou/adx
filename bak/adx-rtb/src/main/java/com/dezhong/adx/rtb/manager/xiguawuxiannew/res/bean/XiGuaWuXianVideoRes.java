package com.dezhong.adx.rtb.manager.xiguawuxiannew.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author zby  2023/2/1 11:12
 */
@Data
public class XiGuaWuXianVideoRes {
    /**
     * 视频封面图片
     */
    private String cover;

    /**
     * 	视频插放完展现图片
     */
    private String endcard;

    /**
     * 视频地址
     */
    private String url;
    /**
     * 视频宽度
     */
    private Integer width;
    /**
     * 视频高度
     */
    private Integer height;

    /**
     * 视频格式
     */
    private String mimetype;

    /**
     * 视频时长，单位：秒
     */
    private Integer duration;

    /**
     * 在播放时间到达最小播放时长后是否允许
     * 出现跳过按钮：
     * 0-不允许跳过(默认)
     * 1-允许跳过
     */
    private Integer skip;

    /**
     * 视频播放完成后展示的 html
     */
    private String afterhtml;
}
