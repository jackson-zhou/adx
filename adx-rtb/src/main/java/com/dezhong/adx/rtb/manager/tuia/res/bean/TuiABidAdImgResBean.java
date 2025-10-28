package com.dezhong.adx.rtb.manager.tuia.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/13
 * 推啊接口返回的是一个JSON
 * TemplateID:1-1(一图一文)、1-2(图文摘要)
 */
@Data
public class TuiABidAdImgResBean {
    //标题(必须)
    private String title;
    //素材 URL(必须)
    private List<String> imgurl;
    //摘要
    private String content;
    //图标 url(非必填字段，以媒体列表要求为 准)
    private String icon;
    //图标 slogan(非必填字段，以媒体列表 要求为准)
    private String icon_title;
}
