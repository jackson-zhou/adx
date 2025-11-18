package com.dezhong.adx.rtb.manager.kuaishou.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2022/07/07.
 */
@Data
public class KuaiShouProductItemInfoBeanRes {
    /** 商品 ID */
    private Long itemId;
    /** 商品主图 */
    private String icon;
    /** 商品名称 */
    private String name;
    /** 价格 */
    private String price;
    /** 原价 */
    private String originPrice;
    /** 优惠券(仅供兼容第一版使用，后续版本使用 */
    private String coupon;
    /** couponList) */
    private List<KuaiShouCouponInfoBeanRes> couponList;

}











