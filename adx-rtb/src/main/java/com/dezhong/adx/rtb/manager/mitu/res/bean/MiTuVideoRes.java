package com.dezhong.adx.rtb.manager.mitu.res.bean;

import lombok.Data;

import java.util.List;

@Data
public class MiTuVideoRes {
    /**
     * 视频地址
     */
    private String url;
    /**
     * 视频素材封面地址
     */
    private String cover;
    /**
     * 广告文本描述，如点击下载查看详情等
     */
    private String desc;
    /**
     * 视频宽度，像素
     */
    private Integer width;
    /**
     * 视频高度，像素
     */
    private Integer height;
    /**
     * 视频时长（秒）
     */
    private Float duration;
    /**
     * 视频播放结束显示尾帧类型:
     * 空/0：没有 ;
     * 1：图片url;
     * 2：html页面 ;
     * 3：html url
     */
    private Integer end_show_type;
    /**
     * 视频播放结束显示尾帧值，存放videoEndShowType对应类型的数据
     */
    private String end_show_value;
    /**
     * 跳转类广告落地页展示上报链接
     */
    private List<String> html_show_tracking;
    /**
     * 跳转类广告落地页点击上报链接
     */
    private List<String> html_click_tracking;
    /**
     * 跳转类广告落地页关闭后进行的上报链接
     */
    private List<String> html_close_tracking;

}
