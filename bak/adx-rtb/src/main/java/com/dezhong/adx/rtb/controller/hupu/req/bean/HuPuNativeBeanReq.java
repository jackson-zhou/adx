package com.dezhong.adx.rtb.controller.hupu.req.bean;

import lombok.Data;

/**
 * @author by cjf on 2022/01/11.
 */
@Data
public class HuPuNativeBeanReq {

    /** 广告标题要求 */
    private  HuPuTitleBeanReq title;
    /** 品牌名要求 */
    private  HuPuBrandBeanReq brand;
    /** 广告图片素材要求 */
    private  HuPuImageBeanReq image_url;
    /** 大图(两图一文)广告，icon图片素材要求 */
    private  HuPuImageBeanReq icon_url;
    /** 广告视频素材要求。1开屏，2信息流，3下拉海报，4悬浮logo，5套框，6横幅，7弹出，0未知 */
    private  HuPuVideoBeanReq video_url;
}
