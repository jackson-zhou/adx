package com.dezhong.adx.rtb.controller.dongqiudi.req.bean;

import lombok.Data;

import java.util.List;

/**
 * @author by cjf on 2021/05/26.
 */
@Data
public class DongQiuDiAppReqBean {

    /** 应用编号	该字段由 "懂球帝联盟" 广告交易平台提供，用于标识流量应用的唯一识别码 */
    private String id;
    /** 应用名称	流量应用名称 */
    private String name;
    /** 应用包名	流量应用包名，例如：“com.hanlin.xxxx” */
    private String bundle;
    /** 应用版本	流量应用版本，例如: 1.0.0 */
    private String ver;
    /** 是否付费	是否是付费应用，1:是，0:否 (默认) */
    private Integer paid;
    /** 关键字列	流量应用分类描述信息，逗号分隔。例如: "军事,汽车,萌宠" 等 */
    private String keywords;
    /** 媒体类型	 */
    private List<String> cat;
}
