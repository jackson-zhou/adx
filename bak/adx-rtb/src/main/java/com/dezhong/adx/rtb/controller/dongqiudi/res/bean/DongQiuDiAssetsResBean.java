package com.dezhong.adx.rtb.controller.dongqiudi.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DongQiuDiAssetsResBean {

    /** 采买编号	资产自增长编号信息，通常是从 1 开始进行自增长的 */
    private Integer id;
    /** 标题信息	如果该字段存在且不为空，则该资产代表“标题”信息资产 */
    private Title title;
    /** 描述信息	品牌名称，描述等 */
    private Datas data;
    /** 图片信息	如果该字段存在且不为空，则该资产代表“图片”信息资产 */
    private Img img;
    /** 视频信息	如果该字段存在且不为空，则该资产代表“视频”信息资产 */
    private DongQiuDiVideResBean video;

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Title {
        /** 广告采买标准，标题信息的文字长度要求，默认: 15 */
        private Integer len;
        /** 内容	标题内容信息 */
        private String  text;
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Img {
        /** 流量售卖位置，广告渲染图片所要求的宽度: 单位：像素 */
        private Integer w;
        /** 流量售卖位置，广告渲染图片所要求的高度: 单位：像素 */
        private Integer h;
        /** 图片访问地址 */
        private String url;
        /** 1: 图标，2:品牌，3:主图 */
        private Integer type;
        /** 默认填写: image/gif，image/jpeg，image/jpg，image/png */
        private List<String> mimes;
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Datas {
        /** 数据类型	2:描述 */
        private Integer type;
        /** 长度	描述文字长度信息 */
        private Integer len;
        /** 内容	描述内容详情文字 */
        private String value;
    }

}
