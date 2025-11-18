package com.dezhong.adx.rtb.manager.jinyimu.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl Create on 2022/08/28 12:01
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JinYiMuAppReq {
    /**
     * app名称
     */
    private String name;
    /**
     * Android是应用的PackageName对于iOS是Bundle Identifier
     */
    private String bundle;
    /**
     * 应用版本
     */
    private String ver;
}
