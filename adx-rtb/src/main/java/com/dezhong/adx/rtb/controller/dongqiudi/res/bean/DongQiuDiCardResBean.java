package com.dezhong.adx.rtb.controller.dongqiudi.res.bean;

import lombok.Data;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
public class DongQiuDiCardResBean {

    /** 链接类型	1:图片链接 2:网页链接 4:HTML 代码 */
    private Integer type;
    /** 物料内容	当 type!=4 时，采用该链接地址 如果为 "图片链接" 时，需要加载该图片，当点击图片时，再执行点击流程，如果存在Deeplink，先执行Deeplink 逻辑然后再执行落地页操作，其中包括“一键下载”和“Deeplink”等 */
    private String url;
    /** HTML 代码片段	当 type=4 时，需要客户端通过 WebView 加载 HTML 代码加以渲染 */
    private String html;
    /** 编码方式	当 type=4 时，通过该编码方式在 WebView 中渲染 HTML 代码 */
    private String charset;
    /** 图标信息	不保证一定填充 */
    private String icon;
    /** 标题信息	卡片页面的标题信息，但不保证一定填充 */
    private String title;
    /** 描述信息	卡片页面的详情描述文字信息，但不保证一定填充 */
    private String content;
    /** 评论总数	不保证一定填充 */
    private String comments;
    /** 应用评分	不保证一定填充 */
    private String endRatting;
    /** 按钮信息	针对下载类广告时，大部分会存在该字段，但不保证一定填充 */
    private DongQiuDiButtonResBean button;

}










