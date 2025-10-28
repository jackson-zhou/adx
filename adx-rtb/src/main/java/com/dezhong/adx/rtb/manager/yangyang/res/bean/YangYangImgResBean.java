package com.dezhong.adx.rtb.manager.yangyang.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/18
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YangYangImgResBean {
    /*	是	图片宽度，图片物料的宽度，单位：像素，如果同时包含视频信息，则该字段也同样代表视频的宽度*/
    private Integer w;
    /*	是	图片高度，图片物料的高度，单位：像素，如果同时包含视频信息，则该字段也同样代表视频的高度*/
    private Integer h;
    /*	是	图片地址，外网地址，多图时按顺序返回展示*/
    private List<String> url;
    /*	是	是否允许跳过，0：不允许；1：允许；默认不允许*/
    private Integer skip;
    /*	否	播放时长，当为视频开屏样式时，该字段有效*/
    private Integer duration;
    /*	否	视频地址，当存在该字段时，代表该位置是视频物料*/
    private String video_url;
    /*	否	强制播放时间，在播放或者展示超过指定的时间后，在skip = 1的前提下允许跳过*/
    private Integer skip_min_time;
}
