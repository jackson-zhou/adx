package com.dezhong.adx.rtb.controller.sanliuling.req.bean;

import lombok.Data;

/**
 * @author Szl
 * @date 2022/3/22 20:51
 */
@Data
public class SanLiuLingImpReq {
    /**
     * impId，从 1 开始计数
     */
    private Integer id;
    /**
     * 底价
     */
    private Double bidfloor;
    /**
     * 广告位宽度
     */
    private Integer width;
    /**
     * 广告位高度
     */
    private Integer height;
    /**
     * 标题长度的最大字数，如不需要标题则为空
     */
    private Integer titleMaxLen;
    /**
     * 描述长度的最大字数，如不需要描述则为空
     */
    private Integer descMaxLen;
    /**
     * 当前请求的广告条数，不填默认为 1，最多为 1
     */
    private Integer count;
    /**
     * 视频广告请求，视频广告请求不能为空
     */
    private SanLiuLingVideoReq video;
    /**
     * 用户定向信息
     */
    private SanLiuLingCustomizedInfoReq customizedInfo;
}
