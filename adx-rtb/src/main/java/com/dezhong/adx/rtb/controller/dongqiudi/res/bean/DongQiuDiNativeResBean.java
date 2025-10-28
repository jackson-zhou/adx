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
public class DongQiuDiNativeResBean {
    /** 原生版本	默认：1.2 */
    private String version;
    /** 物料内容	广告描述资产信息 */
    private List<DongQiuDiAssetsResBean> assets;
}
