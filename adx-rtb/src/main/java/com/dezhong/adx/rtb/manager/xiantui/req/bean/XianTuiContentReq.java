package com.dezhong.adx.rtb.manager.xiantui.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XianTuiContentReq {
    /**
     * 内容唯一标识
     */
    private String id;
    /**
     * 集数
     */
    private Integer episode;
    /**
     * 标题
     */
    private String title;
    /**
     * 所属序列
     */
    private String series;
    /**
     * 季部
     */
    private String season;
    /**
     * 作者
     */
    private String artist;
    /**
     * 基因、类别
     */
    private String genre;
    /**
     * 专辑
     */
    private String album;
    /**
     * 内容生产者信息
     */
    private XianTuiProducerReq producer;
    /**
     * 内容 url，用于买方了解使用的上下文或者审查
     */
    private String url;
    /**
     * 内容 iab 分类
     */
    private List<String> cat;
    /**
     * 内容质量QUALITY_UNKNOWN =0; PROFESSIONAL =1; PROSUMER =2;
     * USER_GENERATED =3;
     */
    private Integer prodq;
    /**
     * 内容类型（游戏，视频，文本等） VIDEO =1;
     * GAME =2; MUSIC =3;
     * APPLICATION =4; TEXT =5;
     * OTHER =6; CONTEXT_UNKNOWN =7;
     */
    private Integer context;
    /**
     * 内容分级（例如 MPAA 电影分级）
     */
    private String contentrating;
    /**
     * 用户打分，点赞数或者星数
     */
    private String userrating;
    /**
     * 媒体评分，按照 QAG 规范ALL_AUDIENCES =1; EVERYONE_OVER_12 =2;
     * MATURE =3;
     */
    private Integer qagmediarating;
    /**
     * 逗号分割的内容关键词信息
     */
    private String keywords;
    /**
     * 是否是实时内容false：否true：是
     */
    private Boolean livestream;
    /**
     * 是否是直接源false：间接源true：直接源
     */
    private Boolean sourerelationship;
    /**
     * 内容长度，视频时长等
     */
    private Integer len;
    /**
     * 内容语言，使用 ISO-639-1-alpha-2
     */
    private String language;
    /**
     * 表示内容是否可嵌套（例如一个可嵌套的视频播 放器）
     * false：不可以true：可以
     */
    private Boolean embeddable;
}
