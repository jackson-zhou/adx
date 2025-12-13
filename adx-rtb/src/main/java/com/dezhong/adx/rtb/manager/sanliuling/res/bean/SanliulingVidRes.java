package com.dezhong.adx.rtb.manager.sanliuling.res.bean;

import lombok.Data;

@Data
public class SanliulingVidRes {
    
    /**
     * 视频的url
     * 类型：string
     * 必填：Y
     */
    private String url;
    
    /**
     * 视频的宽
     * 类型：int32
     * 必填：N
     * 示例：1920
     */
    private Integer width;
    
    /**
     * 视频的高
     * 类型：int32
     * 必填：N
     * 示例：720
     */
    private Integer height;
    
    /**
     * 视频封面图片地址
     * 类型：string
     * 必填：N
     */
    private String imgSrc;
    
    /**
     * 视频长度，秒
     * 类型：int32
     * 必填：Y
     * 示例：4
     */
    private Integer duration;
}