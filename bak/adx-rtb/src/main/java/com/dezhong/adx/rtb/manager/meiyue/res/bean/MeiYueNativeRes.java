package com.dezhong.adx.rtb.manager.meiyue.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/3/24 11:53.
 */
@Data
public class MeiYueNativeRes {
    /**
     * 素材类型，1:图片	2:视频
     */
    private Integer type;
    /**
     * 广告标题
     */
    private String title;
    /**
     * 广告描述
     */
    private String desc;
    /**
     * 图片列表，图文广告时存在
     */
    private List<MeiYueImageRes> imgs;
    /**
     * video 信息，视频广告时存在
     */
    private MeiYueVideoRes video;
}
