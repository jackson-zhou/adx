package com.dezhong.adx.rtb.controller.dongqiudi.res.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
public class DongQiuDiPluginResBean {
    /** 定向编号 */
    private String id;
    /** 广告编号 */
    private String di;
    /** 广告编码 */
    private String pc;
    /** 填充上报 */
    private List<String> res;
    /** 下发上报 */
    private List<String> sed;
}
