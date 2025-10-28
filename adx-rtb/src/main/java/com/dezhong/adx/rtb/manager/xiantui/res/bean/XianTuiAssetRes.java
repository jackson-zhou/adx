package com.dezhong.adx.rtb.manager.xiantui.res.bean;

import lombok.Data;

@Data
public class XianTuiAssetRes {
    /**
     * asset id，必须与请求中的 asset id 保持一致
     */
    private Integer id;
    /**
     * 设置为 1 表示该元素必须被展现
     * default=0
     */
    private Integer required;
    /**
     * 标题
     */
    private XianTuiTitleRes title;
    /**
     * 图片
     */
    private XianTuiImageRes img;
    /**
     * 其他原生元素
     */
    private XianTuiDataRes data;
    /**
     * 每个元素各自的点击链接若缺省，且该元素需要 link 对象时，父link 对象会被使用
     */
    private XianTuiLinkRes link;
    /**
     * 视频, 参考3.3.2.6
     */
    private XianTuiVideoRes video;
}
