package com.dezhong.adx.rtb.manager.meitu.res.bean;

import lombok.Data;

/**
 * @author by szl on 2023/1/9 11:39.
 */
@Data
public class MeiTuImageRes {
    /**
     * 单图，图片地址
     */
    private String url;
    /**
     * 单图，图片大小
     */
    private Integer size;
    /**
     * 单图，图片宽度
     */
    private Integer width;
    /**
     * 单图，图片高度
     */
    private Integer height;
}
