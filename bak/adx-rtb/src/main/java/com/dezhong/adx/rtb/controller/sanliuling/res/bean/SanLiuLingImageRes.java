package com.dezhong.adx.rtb.controller.sanliuling.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl
 * @date 2022/3/23 10:44
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SanLiuLingImageRes {
    /**
     * 广告图片的 url
     */
    private String url;
    /**
     * 图片宽度，如：1200
     */
    private Double width;
    /**
     * 图片高度，如： 500
     */
    private Double height;
    /**
     * urlencode 之后的图片描述，没有留空
     */
    private String desc;
}
