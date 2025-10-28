package com.dezhong.adx.rtb.controller.dongqiudi.req.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
public class DongQiuDiBannerReqBean {

    /** 流量售卖位置，广告渲染图片所要求的宽度: 单位：像素 */
    private Integer w;
    /** 流量售卖位置，广告渲染图片所要求的高度: 单位：像素 */
    private Integer h;
    /** 流量售卖位在设备屏幕上显示的位置编号，此处默认填写: 0 */
    private Integer pos;
    /** 图片类型编号，此处默认填 "3" */
    private Integer type;
    /** 默认填写: image/gif，image/jpeg，image/jpg，image/png */
    private List<String> mimes;

}
