package com.dezhong.adx.rtb.manager.puxing.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/3/27 19:18.
 */
@Data
public class PuXingMaterialRes {
    /**
     * 描述
     */
    private String desc;
    /**
     * 图标地址
     */
    private String icon;
    /**
     * 图⽚素材地址列表
     */
    private List<String> imgList;
    /**
     * 素材高度
     */
    private Integer materialHeight;
    /**
     * 素材宽度
     */
    private Integer materialWidth;
    /**
     * 标题
     */
    private String title;
}
