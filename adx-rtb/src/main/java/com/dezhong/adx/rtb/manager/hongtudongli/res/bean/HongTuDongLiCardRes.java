package com.dezhong.adx.rtb.manager.hongtudongli.res.bean;

import lombok.Data;

/**
 * @author by szl on 2022/11/22 18:05.
 */
@Data
public class HongTuDongLiCardRes {
    /**
     * 1：图片链接 2：网页链接 4：HTML代码
     */
    private Integer type;
    /**
     * 当 type!=4 时，采用该链接地址
     * 如果为 "图片链接" 时，需要加载该图片，当点击图片时，再执行点击流程，如果存在Deeplink，先执行 Deeplink 逻辑然后再执行落地页操作，其中包括“一键下载”和 “Deeplink”
     * 等
     */
    private String url;
    /**
     * type为4时，客户端通过webview加载
     */
    private String html;
    /**
     * type为4时，html的编码方式
     */
    private String charset;
    /**
     * icon图标地址
     */
    private String icon;
    /**
     * title标题信息
     */
    private String title;
    /**
     * content描述信息
     */
    private String content;
    /**
     * 评论总数
     */
    private Integer comments;
    /**
     * 应用评分
     */
    private Integer rating;
    /**
     * 按钮信息，下载类大部分存在
     */
    private HongTuDongLiButtonRes button;
}
