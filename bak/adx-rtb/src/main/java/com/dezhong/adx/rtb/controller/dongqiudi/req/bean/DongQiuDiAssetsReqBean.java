package com.dezhong.adx.rtb.controller.dongqiudi.req.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
public class DongQiuDiAssetsReqBean {

    // @formatter:off

    /** 广告采买标准，编号信息，建议从 1 开始，例如：1，2，3，4 ... ... */
    private Integer id;
    /** 广告采买标准，标题信息，当存在针对标题信息由要求的采买标准，该字段为必填选项 */
    private Title title;
    /** 广告采买标准，描述信息，品牌信息等内容的采买要求，当广告样式为 "原生图文" 或者 "激励视频" 时，必填项 */
    private Datas data;
    /** 广告采买标准，图片内容信息要求，当广告样式为图文广告或者图片广告时，该字段为必填选项 */
    private Img img;
    /** 视频广告采买标准描述信息，当广告样式为“视频信息流”时，该字段为必填选项 */
    private DongQiuDiVideoReqBean video;
    /** 强制状态，1:必须准守   0:选择遵守 */
    private Integer required;
    // @formatter:on

    @Data
    public static class Title {
        /** 广告采买标准，标题信息的文字长度要求，默认: 15 */
        private Integer len;
    }

    @Data
    public static class Img {
        /** 流量售卖位置，广告渲染图片所要求的宽度: 单位：像素 */
        private Integer w;
        /** 流量售卖位置，广告渲染图片所要求的高度: 单位：像素 */
        private Integer h;
        /** 流量售卖位在设备屏幕上显示的位置编号，此处默认填写: 0 */
        private Integer pos;
        /** 1: 图标，2:品牌，3:主图 */
        private Integer type;
        /** 默认填写: image/gif，image/jpeg，image/jpg，image/png */
        private List<String> mimes;
    }

    @Data
    public static class Datas {
        /** 广告采买标准，文字数据类别信息 ( 2:描述信息 )，默认要求的是描述信息 */
        private Integer type;
        /** 广告采买标准，文字长度要求，默认: 25 */
        private Integer len;
    }

}
