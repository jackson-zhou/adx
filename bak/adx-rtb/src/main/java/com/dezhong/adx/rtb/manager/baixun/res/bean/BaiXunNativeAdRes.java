package com.dezhong.adx.rtb.manager.baixun.res.bean;

import lombok.Data;

import java.util.List;

@Data
public class BaiXunNativeAdRes {
    /**
     * 信息流标题
     */
    private String title;
    /**
     * 信息流描述
     */
    private String desc;
    /**
     * 信息流图片数组
     */
    private List<BaiXunImageDataRes> images;
}
