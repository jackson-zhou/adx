package com.dezhong.adx.rtb.manager.kuaishou.res.bean;

import lombok.Data;

/**
 * @author by cjf on 2022/07/07.
 */
@Data
public class KuaiShouCouponInfoBeanRes {
    /** 名称，如 “满 5 减 1” */
    private String displayName;
    /** 标题，如“专享优惠券” */
    private String displayTitle;
    /** 面额，如"20"，表示 20 元优惠券 */
    private String displayValue;
    /** 券类型：平台券，店铺券 */
    private String displayType;
    /** button 文本，如 “立即领取” */
    private String displayActionWords;
}
