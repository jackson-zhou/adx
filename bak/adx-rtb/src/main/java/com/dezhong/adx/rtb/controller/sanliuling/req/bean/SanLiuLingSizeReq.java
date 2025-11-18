package com.dezhong.adx.rtb.controller.sanliuling.req.bean;

import lombok.Data;

/**
 * @author Szl
 * @date 2022/3/22 20:50
 */
@Data
public class SanLiuLingSizeReq {
    /**
     * 允许的视频尺寸宽度，默认为 0 不限制
     */
    private Integer width;
    /**
     * 允许的视频尺寸高度，默认为 0 不限制
     */
    private Integer height;
}
