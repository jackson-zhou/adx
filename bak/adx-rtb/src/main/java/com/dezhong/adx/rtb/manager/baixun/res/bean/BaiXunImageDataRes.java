package com.dezhong.adx.rtb.manager.baixun.res.bean;

import lombok.Data;

@Data
public class BaiXunImageDataRes {
    /**
     * 对应 BidRequest 中 native 中的Image 的 sn
     */
    private Integer sn;
    /**
     * 图片地址
     */
    private String imageurl;
    /**
     * 图片宽，单位像素
     */
    private Integer w;
    /**
     * 图片高，单位像素
     */
    private Integer h;
}
