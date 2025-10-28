package com.dezhong.adx.rtb.manager.leyi.res.bean;

import lombok.Data;

/**
 * <p>
 *
 * @version v.1.0.0
 * @author: Szl
 * @date: 2023/02/13 11:21
 */
@Data
public class LeYiVideoRes {
    /**
     * 视频地址
     */
    private String url;
    /**
     * 视频宽度，像素,
     */
    private Integer W;
    /**
     * 视频高度,像素,
     */
    private Integer h;
    /**
     * 视频类型例如: video/mp4
     */
    private String type;
    /**
     * 视频大小，单位是kb
     */
    private Integer kb;
    /**
     * 视频长度，单位秒
     */
    private Integer duration;
}
