package com.dezhong.adx.rtb.manager.yueke.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/27
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueKeCardResBean {
    /* Y    链接类型，1:图片链接 2:网页链接 4:HTML代码*/
    private Integer type;
    /* N    物料内容，当 type!=4 时，采用该链接地址 如果为 "图片链接" 时，需要加载该图片，当点击图片时，再执行点击流程*/
    private String url;
    /* N    Html 代码片段 当 type=4 时，需要客户端通过 WebView 加载 HTML 代码加以渲染*/
    private String html;
    /* N    编码方式，当 type=4 时，用该编码方式在 WebView 中渲染 HTML 代码*/
    private String charset;
    /* N    图标信息*/
    private String icon;
    /* N    卡片页面的标题信息*/
    private String title;
    /* N    `卡片页面的详情描述文字信息 `*/
    private String content;
    /* N    评论总数*/
    private Integer comments;
    /* N    应用评分*/
    private Integer endRatting;
    /* N    按钮信息，针对下载类广告时，大部分会存在该字段*/
    private YueKeButtonReqBean button;
}
