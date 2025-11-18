package com.dezhong.adx.rtb.manager.yueke.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/27
 */
@Data
@AllArgsConstructor
@Builder
@Accessors(chain = true)
public class YueKeVideoResBean {
    /*N    视频物料的宽度，单位: 像素*/
    private Integer w;
    /*N    视频物料的高度, 单位: 像素*/
    private Integer h;
    /*Y    1:原生视频, 2:激励视频*/
    private Integer type;
    /*N    单位:KB*/
    private Integer size;
    /*N    video/mp4*/
    private String mimes;
    /*Y    视频物料的访问地址*/
    private String iurl;
    /*N    单位:秒*/
    private Integer duration ;
    /*N    视频物料的封面图信息*/
    private YueKeImgResBean cover;
    /*N    是否允许跳过:0 :不允许， 1 :允许*/
    private Integer skip;
    /*N    强制播放时长，单位: 秒*/
    private Integer skipMinTime;
    /*N    最长缓存时间，单位: 毫秒, 当 type==2 时，该字段才有效*/
    private Integer preloadTtl;
    /*N    视频尾帧信息，视频播放完成后展示内容，当 type==2 时，该字段才有效*/
    private YueKeCardResBean card;
    /*N    广告描述资产信息*/
    private List<YueKeAsstesResBean> assets;
}
