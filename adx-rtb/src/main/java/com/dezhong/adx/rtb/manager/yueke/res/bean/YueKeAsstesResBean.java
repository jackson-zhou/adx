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
public class YueKeAsstesResBean {
    /* Y    采买编号，资产自增长编号信息，通常是从 1 开始进行自增长的*/
    private Integer id;
    /* N    标题信息*/
    private YueKeTitleResBean title;
    /*  N    品牌名称，描述等*/
    private YueKeDataResBean data;
    /*   N    图片信息*/
    private YueKeImgResBean img;
    /* N    视频信息*/
    private YueKeVideoResBean video;
}
