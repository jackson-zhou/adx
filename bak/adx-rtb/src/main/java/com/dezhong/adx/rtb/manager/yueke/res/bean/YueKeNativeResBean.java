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
public class YueKeNativeResBean {
    /*       Y    原生版本， 默认:1.2*/
    private String version ;
    /*       Y    广告描述资产信息*/
    private List<YueKeAsstesResBean> assets  ;
}
