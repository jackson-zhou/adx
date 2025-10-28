package com.dezhong.adx.rtb.manager.yangyang.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/18
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YangYangEndResBean {
    /*	否	链接类型；1：图片链接；2：网页链接；3：HTML代码*/
    private Integer type;
    /*	否	物料内容，当 type 不等于 3 时，采用该链接地址，当 type = 1时，需要加载该图片，当点击图片时，再执行点击流程，如果存在deepLink，先执行deepLink逻辑然后再执行落地页操作，其中包括"一键下载"和"deepLink"等*/
    private String url;
    /*	否	TML代码，当type=3时，需要客户端通过WebView加载HTML代码渲染*/
    private String html;
    /*	否	编码方式，当type=3时，需要在WebView中渲染*/
    private String charset;
    /*	否	图标信息，不一定有*/
    private String icon;
    /*	否	标题信息，不一定有*/
    private String title;
    /*	否	页面内容，不一定有*/
    private String content;
    /*	否	评论数，不一定有*/
    private Integer comments;
    /*	否	应用评分，不一定有*/
    private Integer end_ratting;
    /*	否	按钮显示文字，如无返回，下载类广告默认"免费下载"，跳转类默认"查看详情"*/
    private String button_text;
    /*	否	点击按钮后跳转的目标地址*/
    private String click_url;
}
