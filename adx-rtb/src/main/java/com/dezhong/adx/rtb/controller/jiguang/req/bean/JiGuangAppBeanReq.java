package com.dezhong.adx.rtb.controller.jiguang.req.bean;

import lombok.Data;

/**
 * @author Szl
 * @date 2022/6/6 14:48
 */
@Data
public class JiGuangAppBeanReq {
    /**
     * 极光联盟定义的应用id（目前使用的是appkey的md5值）
     */
    private String id;
    /**
     * 应用包名
     */
    private String bundle;
    /**
     * 一级行业类目
     */
    private String category;
    /**
     * 二级行业类目
     */
    private String sub_category;

}
