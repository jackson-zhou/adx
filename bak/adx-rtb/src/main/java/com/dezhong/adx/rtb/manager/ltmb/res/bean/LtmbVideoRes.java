package com.dezhong.adx.rtb.manager.ltmb.res.bean;

import lombok.Data;

/**
 * @author by szl on 2024/4/2 11:16.
 */
@Data
public class LtmbVideoRes {
    /**
     * 视频地址
     */
    private String url;
    /**
     * 视频宽
     */
    private Integer w;
    /**
     * 视频高
     */
    private Integer h;
    /**
     * 视频类型 ， 例如 ： video/mp4
     */
    private String type;
    /**
     * 视频大小， 单位 kb
     */
    private String size;
    /**
     * 视频长度， 单位秒
     */
    private Integer duration;
}
