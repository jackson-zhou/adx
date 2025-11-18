package com.dezhong.adx.rtb.manager.ltmb.res.bean;

import lombok.Data;

/**
 * @author by szl on 2024/4/2 11:14.
 */
@Data
public class LtmbAppRes {
    /**
     * 应用名称
     */
    private String name;
    /**
     * 应用图标
     */
    private String icon;
    /**
     * 应用包名
     */
    private String bundle;
    /**
     * 应用大小， 单位字节
     */
    private String size;
}
