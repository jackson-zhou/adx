package com.dezhong.adx.rtb.manager.zhongmeng.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/11/27 17:07.
 */
@Data
public class ZhongMengMultiAdItemRes {
    /**
     * 广告位ID
     */
    private String adslotId;
    /**
     * html样式广告返回
     */
    private String htmlSnippet;
    /**
     * 广告唯一标识
     */
    private String adKey;
    /**
     * 广告清单过期时间的时间戳
     */
    private Long expireTime;
    /**
     * 物料单元
     */
    private List<ZhongMengAdMaterialMetaRes> materialMetas;
    /**
     * 广告监测数据
     */
    private List<ZhongMengAdTrackingRes> adTracking;

}
