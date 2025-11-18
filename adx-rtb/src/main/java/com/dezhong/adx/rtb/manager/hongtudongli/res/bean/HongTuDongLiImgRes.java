package com.dezhong.adx.rtb.manager.hongtudongli.res.bean;

import lombok.Data;

/**
 * @author by szl on 2022/11/22 18:19.
 */
@Data
public class HongTuDongLiImgRes {
    private String url;
    private Integer w;
    private Integer h;
    /**
     * 图片类型，1:icon;2:logo;3:main
     */
    private Integer type;
}
