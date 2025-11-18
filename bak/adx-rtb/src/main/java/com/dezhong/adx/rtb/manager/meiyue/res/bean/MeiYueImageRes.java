package com.dezhong.adx.rtb.manager.meiyue.res.bean;

import lombok.Data;

/**
 * @author by szl on 2023/3/24 11:52.
 */
@Data
public class MeiYueImageRes {
    /**
     * 1: icon 图标，2:主图
     */
    private Integer type;
    /**
     * 物料的宽度
     */
    private Integer w;
    /**
     * 物料的高度
     */
    private Integer h;
    /**
     * 图片 url
     */
    private String url;
    /**
     * 图片格式 image/gif， image/jpeg， image/jpg ，image/png
     */
    private String mimes;
}
