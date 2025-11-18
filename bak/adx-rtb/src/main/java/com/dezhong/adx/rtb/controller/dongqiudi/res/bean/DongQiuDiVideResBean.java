package com.dezhong.adx.rtb.controller.dongqiudi.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DongQiuDiVideResBean {

    /** 物料宽度	视频物料的宽度，单位: 像素 */
    private Integer w;
    /** 物料高度	视频物料的高度, 单位: 像素 */
    private Integer h;
    /** 视频类型	1 :原生视频, 2 :激励视频 */
    private Integer type;
    /** 文件大小	KB */
    private Integer size;
    /** 视频类型	video/mp4 */
    private String mimes;
    /** 视频地址	视频物料的访问地址 */
    private String url;
    /** 视频时长	单位：秒 */
    private Integer duration;
    /** 封面信息	视频物料的封面图信息，数据结构与 Banner 一致 */
    private DongQiuDiBannerResBean cover;
    /** 允许跳过	0 :不允许， 1 :允许 */
    private Integer skip;
    /** 强制播放时长	单位: 秒 */
    private Integer skipMinTime;
    /** 最长缓存的时间	单位: 毫秒, 当 type==2 时，也就是激励视频时，该字段才有效 */
    private Integer preloadTtl;
    /** 视频尾帧信息	只有当激励视频的时候才会返回该字段 */
    private DongQiuDiCardResBean card;
    /** 广告资产信息	广告描述资产信息 */
    private List<Object> assets;

}
