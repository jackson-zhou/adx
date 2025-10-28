package com.dezhong.adx.rtb.manager.yixin.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/4/20 18:33
 */
@Data
public class YiXinAdResponseExtraRes {
    /**
     * ⼴点通转化上报地址 @宏替换 - ⼴点通专⽤
     */
    private String conversion_link;
    /**
     * 是否为⼴点通⼴告，0：否 1：是
     */
    private Integer gdt;
    /**
     * 上报地址
     */
    private List<String> author_name;
    /**
     * 作者logo
     */
    private String author_logo;
    /**
     * 浏览
     */
    private Integer browse;
    /**
     * 评论
     */
    private Integer comment;
    /**
     * 赞
     */
    private Integer vote_up;
    /**
     * ⼴告样式名称
     */
    private String style_name;
    /**
     * 竞标价格，分/CPM
     */
    private Float price;
}
