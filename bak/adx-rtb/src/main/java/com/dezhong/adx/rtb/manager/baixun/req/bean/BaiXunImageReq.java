package com.dezhong.adx.rtb.manager.baixun.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BaiXunImageReq {
    /**
     * 是否必须
     */
    private Integer required;
    /**
     * 序号，*如果广告需要多张图片，那么响应中的图片的序号要与请求中的一致
     */
    private Integer sn;
    /**
     * 图片宽，单位像素
     */
    private Integer w;
    /**
     * 图片高，单位像素
     */
    private Integer h;
}
