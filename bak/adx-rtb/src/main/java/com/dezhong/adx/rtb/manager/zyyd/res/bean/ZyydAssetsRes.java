package com.dezhong.adx.rtb.manager.zyyd.res.bean;

import lombok.Data;

/**
 * @author by cjf on 2021/06/18.
 */
@Data
public class ZyydAssetsRes {

    /** asset ID, 必须与request 里的asset ID相对应 */
    private Integer id;
    /** 此素材是否必须显示， 1， 必须， 0， 可以有选择性显示 */
    private Integer required;
    /** title 对象 */
    private ZyydAssetsTitleRes title;
    /** image 对象 */
    private ZyydAssetsImgRes img;
    /** video 对象 */
    private ZyydAssetsVideRes video;
    /** data 对象 */
    private ZyydAssetsDataRes data;
}
