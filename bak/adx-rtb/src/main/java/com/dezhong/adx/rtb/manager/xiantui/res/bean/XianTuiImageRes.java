package com.dezhong.adx.rtb.manager.xiantui.res.bean;

import lombok.Data;

@Data
public class XianTuiImageRes {
    /**
     * 图片 url
     */
    private String url;
    /**
     * 图片宽
     */
    private Integer w;
    /**
     * 图片高
     */
    private Integer h;
    /**
     * 参考请求中的 img type，图片元素的类型，无此字段时会判断为主图
     */
    private Integer type;
}
