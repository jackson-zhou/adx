package com.dezhong.adx.rtb.manager.yongqi.res.bean;

import lombok.Data;

/**
 * @author by szl on 2024/3/5 12:31.
 */
@Data
public class YongQiImageRes {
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
