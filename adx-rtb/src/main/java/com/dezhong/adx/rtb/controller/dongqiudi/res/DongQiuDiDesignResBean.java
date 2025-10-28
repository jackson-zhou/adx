package com.dezhong.adx.rtb.controller.dongqiudi.res;

import lombok.Data;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
public class DongQiuDiDesignResBean {
    /** 广告位比例宽	广告渲染时的等比例宽 */
    private Integer raw;
    /** 广告位比例高	广告渲染时的等比例高 */
    private Integer rah;
    /** 广告位最优尺寸宽	广告渲染时的最优尺寸宽 */
    private Integer opw;
    /** 广告位最优尺寸高	广告渲染时的最优尺寸高 */
    private Integer oph;
}
