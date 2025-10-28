package com.dezhong.adx.rtb.manager.tuia.req.bean;

import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * @author by wenfang.shen on 2022/10/12
 */
@Data
@Builder
public class TuiAAppReqBean {
    /*Y		在 ssp 的唯一标识 ID*/
    private String id;
    /*Y		应用名称*/
    private String name;
    /*Y		APP 包名，具有唯一性*/
    private String bundle;
    /*N		APP 版本号*/
    private String ver;
    /*N		APP 关键字描述*/
    private List<String> keywords;
    /*N		拓展字段*/
    private String ext;
}
