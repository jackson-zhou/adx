package com.dezhong.adx.rtb.manager.szyd.res.bean;

import lombok.Data;

/**
 * @author by szl on 2024/1/3 10:06.
 */
@Data
public class SZYDVideoRes {
    /**
     * 素材地址
     */
    private String url;
    /**
     * 素材宽度
     */
    private Integer w;
    /**
     * 素材⾼度
     */
    private Integer h;
    /**
     * 视频时⻓
     */
    private Integer duration;
    /**
     * 视频封⾯图
     */
    private String cover;
}
