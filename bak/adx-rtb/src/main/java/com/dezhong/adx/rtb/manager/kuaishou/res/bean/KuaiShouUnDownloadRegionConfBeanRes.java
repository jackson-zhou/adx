package com.dezhong.adx.rtb.manager.kuaishou.res.bean;

import lombok.Data;

/**
 * @author by cjf on 2022/07/07.
 */
@Data
public class KuaiShouUnDownloadRegionConfBeanRes {
    /** 物料区跳转行为
     * 0：可点击，默认值
     * 1：不可点
     * */
    private Integer materialJumpType;
    /** actionBar 跳转行为
     * 0：可点击，默认值
     * 1：不可点
     * */
    private Integer actionBarType;
    /** 非actionBar 跳转行为
     * 0：可点击，默认值
     * 1：不可点
     * */
    private Integer describeBarType;
}
