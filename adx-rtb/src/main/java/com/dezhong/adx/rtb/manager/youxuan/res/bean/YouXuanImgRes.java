package com.dezhong.adx.rtb.manager.youxuan.res.bean;

import lombok.Data;

/**
 * @author Szl Create on 2022/10/07 15:15
 */
@Data
public class YouXuanImgRes {
    private String url;
    private Integer w;
    private Integer h;
    /**
     * 图片类型，1:icon;2:logo;3:main
     */
    private Integer type;
}
