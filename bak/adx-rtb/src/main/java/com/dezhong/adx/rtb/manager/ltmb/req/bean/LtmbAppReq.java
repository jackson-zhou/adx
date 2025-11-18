package com.dezhong.adx.rtb.manager.ltmb.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2024/4/2 10:50.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LtmbAppReq {
    /**
     * 应用 id
     */
    private String id;
    /**
     * 应用名称
     */
    private String name;
    /**
     * 包名
     */
    private String bundle;
    /**
     * 应用版本
     */
    private String ver;
    /**
     * 包路径
     */
    private String packages;
}
