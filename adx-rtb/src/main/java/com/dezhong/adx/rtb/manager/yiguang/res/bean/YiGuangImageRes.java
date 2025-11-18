package com.dezhong.adx.rtb.manager.yiguang.res.bean;

import lombok.Data;

/**
 * @author by szl on 2023/11/8 10:47.
 */
@Data
public class YiGuangImageRes {
    /**
     * 图片地址
     */
    private String url;
    /**
     * 图片宽度，单位：像素
     */
    private Integer width;
    /**
     * 图片高度，单位：像素
     */
    private Integer height;
}
