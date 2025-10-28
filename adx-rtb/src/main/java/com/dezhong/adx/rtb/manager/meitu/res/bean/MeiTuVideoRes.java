package com.dezhong.adx.rtb.manager.meitu.res.bean;

import lombok.Data;

/**
 * @author by szl on 2023/1/9 11:42.
 */
@Data
public class MeiTuVideoRes {
    /**
     * 视频地址
     */
    private String url;
    /**
     * 视频大小
     */
    private Integer size;
    /**
     * 视频宽度
     */
    private Integer width;
    /**
     * 视频高度
     */
    private Integer height;
    /**
     * 视频时长
     */
    private Integer duration;
}
