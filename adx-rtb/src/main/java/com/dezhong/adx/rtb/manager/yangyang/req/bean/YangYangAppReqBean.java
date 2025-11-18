package com.dezhong.adx.rtb.manager.yangyang.req.bean;

import lombok.Builder;
import lombok.Data;

/**
 * @author by wenfang.shen on 2022/10/18
 */
@Data
@Builder
public class YangYangAppReqBean {
    /*	是	应用名称，流量应用名称*/
    private String name;
    /*	是	应用包名 - 流量应用包名，例如：com.test.app*/
    private String bundle;
    /*	否	用版本名称 - 流量应用版本，例如：1.0.0*/
    private String pkg_version;
    /*	否	应用版本号，例如：25*/
    private Integer pkg_version_code;
    /*	否	是否付费应用，1：是；0：否（默认）*/
    private Integer paid;
}
