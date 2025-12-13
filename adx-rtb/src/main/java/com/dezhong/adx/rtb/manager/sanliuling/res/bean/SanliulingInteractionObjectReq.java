package com.dezhong.adx.rtb.manager.sanliuling.res.bean;

import lombok.Data;

@Data
public class SanliulingInteractionObjectReq {
    
    /**
     * 落地页地址
     * 类型：string
     * 必填：Y
     * 描述：落地页地址，浏览或者下载类广告或者视频类广告或者直达
     * 示例：http://www.多赢.com
     */
    private String url;
    
    /**
     * (应用)介绍url
     * 类型：string
     * 必填：N
     * 描述：(应用)介绍url
     */
    private String intro_url;
    
    /**
     * deeplink地址
     * 类型：string
     * 必填：N
     * 描述：deeplink地址，优先级高于down_url
     */
    private String deeplink;
}