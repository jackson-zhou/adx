package com.dezhong.adx.rtb.manager.unite.req.bean;

import com.alibaba.fastjson.annotation.JSONField;
import com.dezhong.adx.rtb.bean.bid.Pmp;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by cjf on 2021/04/04.
 */
@Data
public class UniteImpReqBean {
    // @formatter:off
    /** 曝光ID，在同一次请求中，区分不同的广告位 */
    private String id;
    /** 广告位类型： 1 – banner 2 – 开屏 3 – 插屏 4 – 原生 5 – 激励视频 */
    private Integer type;
    /** 广告位ID */
    private String tagid;
    /** banner对象（单图/三图信息流、插屏、开屏、banner） */
    private Banner banner;
    /** video对象（非激励视频、激励视频）*/
    private Video video;
    /** 私有市场交易 */
    private Pmp pmp;
    /** 是否支持deeplink，0-不支持 1-支持（默认0） */
    private Integer dplink;
    /** 底价 */
    private Integer bidfloor;
    /** 利润,分 */
    @JSONField(serialize = false)
    private Integer rofit;
    private UniteImpExtReqBean ext;
    // @formatter:on

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Banner {
        // @formatter:off
        /** 展示的宽度，以像素为单位，如果没有指定`wmin`以及`wmax`, 这个值指的就是需要的展示宽度，否则指的是一个期望宽度 */
        private Integer w;
        /** 展示的高度，以像素为党委，如果没有指定`hmin`以及`hmax`, 这个值指的就是需要的展示高度， 否则指的是一个期望高度 */
        private Integer h;
        /** 广告位最大宽度 */
        private Integer wmax;
        /** 广告位最大高度 */
        private Integer wmin;
        /** 广告位最小的宽度 */
        private Integer hmax;
        /** 广告位最小的高度 */
        private Integer hmin;
        /** 广告位图片数量 */
        private Integer iamount;
        /** 支持的内容mime-type. 常用的mime-type包括application/x-shockwave-flash, image/jpg以及 image/gif. */
        private List<String> mimes;
        // @formatter:on
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Video {
        // @formatter:off
        /** 播放器宽（广告位尺寸）  */
        private Integer w;
        /** 播放器高（广告位尺寸）  */
        private Integer h;
        /** 视频最短时长（单位：秒）*/
        private Integer minduration;
        /** 视频最长时长（单位：秒） */
        private Integer maxduration;
        /** 支持的内容mime-type， 常用的类型包括用于windows媒体的video/x-ms-wmv以及用于Flash视频的video/x-flv. */
        private List<String> mimes;
        // @formatter:on
    }
}
