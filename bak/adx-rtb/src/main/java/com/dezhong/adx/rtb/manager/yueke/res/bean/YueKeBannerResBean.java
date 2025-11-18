package com.dezhong.adx.rtb.manager.yueke.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/26
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueKeBannerResBean {
    /*  N    物料的宽度，单位: 像素*/
    private Integer w;
    /*  N    物料的高度，单位: 像素*/
    private Integer h;
    /*  Y    图片物料网络访问地址*/
    private String iurl;
    /*  N    image/gif， image/jpeg， image/jpg ，image/png*/
    private String mimes;
    /*  N    开屏视频广告是否允许跳过，默认值:0:不允许，1:允许*/
    private Integer skip ;
    /*  N    `当样式为视频开屏样式时，该字段有效 `*/
    private Integer duration;
    /*  Y    开屏视频广告时必填*/
    private String videoUrl;
    /*  N    在播放或者展示超过指定的时间后，在 skip=1 的前提下允许跳过*/
    private Integer skipMinTime;
}
