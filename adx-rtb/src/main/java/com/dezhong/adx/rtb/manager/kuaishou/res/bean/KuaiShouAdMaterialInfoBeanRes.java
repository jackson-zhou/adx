package com.dezhong.adx.rtb.manager.kuaishou.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/5/23 18:32
 */
@Data
public class KuaiShouAdMaterialInfoBeanRes {
    /**
     * 广告素材总体类型 1：视频 2：单图 3：多图
     */
    private Integer materialType;
    /**
     * 具体素材信息
     */
    private List<KuaiShouMaterialFeatureBeanRes> materialFeature;
}
