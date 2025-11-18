package com.dezhong.adx.rtb.manager.yiguang.res.bean;

import lombok.Data;

/**
 * @author by szl on 2023/11/8 10:47.
 */
@Data
public class YiGuangVideoRes {
    /**
     * 视频地址
     */
    private String url;
    /**
     * 视频时长，单位：秒
     */
    private Integer duration;
    /**
     * 视频大小，单位：KB
     */
    private Integer size;
    /**
     * 视频封面图片或视频后贴片图片，详见 Image对象
     */
    private YiGuangImageRes cover;
    /**
     * 视频协议类型
     */
    private Integer protocol;
}
