package com.dezhong.adx.rtb.manager.jinyimu.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author Szl Create on 2022/08/28 12:07
 */
@Data
public class JinYiMuAppInfoRes {
    /**
     * 应用开发者
     */
    private String developer;
    /**
     * 应用介绍
     */
    private String intro;
    /**
     * 应用介绍
     */
    private String ico;
    /**
     * 应用版本
     */
    private String ver;
    /**
     * 应用大小（KB）
     */
    private Integer size;
    /**
     * 应用评分
     */
    private String score;
    /**
     * iOS市场应用编号
     */
    private String storeid;
    /**
     * 权限网址
     */
    private String permissionurl;
    /**
     * 隐私网址
     */
    private String privacyurl;
    /**
     * 权限列表，{"name":"","desc":""}由name,desc两个字段组成的数组对象
     */
    private List<Object> permissionList;
}
