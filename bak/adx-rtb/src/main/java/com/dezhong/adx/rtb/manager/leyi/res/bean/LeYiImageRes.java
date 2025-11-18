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
public class LeYiImageRes {
    /**
     * 图片地址
     */
    private String url;
    /**
     * 图片宽度，像素，
     */
    private Integer w;
    /**
     * 图片高度,像素,
     */
    private Integer h;
    /**
     * 图片类型例如: image/jpg
     * image/jpeg image/png
     */
    private String type;
    /**
     * 图片尺寸，单位是kb
     */
    private Integer kb;
}
