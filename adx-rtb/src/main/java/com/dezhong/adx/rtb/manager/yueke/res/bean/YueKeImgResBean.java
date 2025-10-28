package com.dezhong.adx.rtb.manager.yueke.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author by wenfang.shen on 2022/10/27
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueKeImgResBean {
    /*  N    图片尺寸: 宽度*/
    private Integer w;
    /*  N    图片尺寸: 高度*/
    private Integer h;
    /* Y    图片访问地址*/
    private String iurl;
    /* N    图片格式类型*/
    private String mimes;
    /*  Y    图片用途类型，1: 图标，2:品牌，3:主图*/
    private Integer type;
}
