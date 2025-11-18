package com.dezhong.adx.rtb.manager.yunxi.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;


@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YunXiVideoCardResBean {
    /*位置：1封面、2后贴                  2*/
    private Integer location;
    /*贴片类型 1：图片链接 、2：HTML代码  1*/
    private Integer type;
    /*图片链接，type=1时填充该字段        http://yunxi.cn/media/v1/0f0.jpg*/
    private String url;
    /*html代码，type=2时填充该字段        -*/
    private String html;
    /*html的编码方式，type=2时填充该字段  utf8*/
    private String charset;
    /*icon图标地址                        http://yunxi.cn/media/v1/icon.jpg*/
    private String icon;
    /*视频标题                            -*/
    private String title;
    /*视频描述                            -*/
    private String des;
    /*评论总数                            -*/
    private Integer comment;
    /*应用评分                            -*/
    private Integer rating;
    /*按钮文字，下载类大部分存在          -*/
    private String btn;
    /*按钮url（有可能按钮是张图片）       -*/
    private String btn_url;
}
