package com.dezhong.adx.rtb.manager.sanliuling.res.bean;

import lombok.Data;

@Data
public class SanliulingImgRes {
    
    /**
     * 图片的url
     * 类型：string
     * 必填：Y
     */
    private String url;
    
    /**
     * 图片的宽
     * 类型：int32
     * 必填：N
     * 示例：320
     */
    private Integer width;
    
    /**
     * 图片的高
     * 类型：int32
     * 必填：N
     * 示例：50
     */
    private Integer height;
    
    /**
     * 图片的md5值,用于图片下载完整性校验
     * 类型：string32
     * 必填：N
     */
    private String md5;
    
    /**
     * 图片类型: 1-主图;2-icon图;3-button图
     * 类型：int32
     * 必填：Y
     */
    private Integer type;
}