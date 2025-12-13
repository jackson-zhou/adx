package com.dezhong.adx.rtb.manager.sanliuling.res.bean;

import lombok.Data;

import java.util.List;

/**
 * Ads Object - 广告对象详述
 * ▼ 3.1.1 Ads Object详述
 */
@Data
public class SanliulingAdsRes {
    
    /**
     * 标记该广告对应的广告位id
     * 类型：string
     * 必填：Y
     * 示例：5kLFGJ5S3J
     */
    private String adspace_id;
    
    /**
     * Creative对象列表，多赢返回的创意列表
     * 类型：list of object
     * 必填：Y
     * 描述：如果广告位请求多个创意，那么多赢会填充多个创意
     */
    private List<SanliulingCreativeRes> creative;
}