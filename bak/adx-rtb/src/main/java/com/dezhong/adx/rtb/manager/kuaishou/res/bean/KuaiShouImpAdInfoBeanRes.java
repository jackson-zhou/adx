package com.dezhong.adx.rtb.manager.kuaishou.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl
 * @date 2022/5/23 19:24
 */
@Data
public class KuaiShouImpAdInfoBeanRes {
    /**
     * 当前广告对应的广告位 id
     */
    private Long posId;
    /**
     * 下发广告具体信息
     */
    private List<KuaiShouAdInfoBeanRes> adInfo;
}
