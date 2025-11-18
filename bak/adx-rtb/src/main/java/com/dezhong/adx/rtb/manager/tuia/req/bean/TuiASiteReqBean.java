package com.dezhong.adx.rtb.manager.tuia.req.bean;

import lombok.Data;

/**
 * @author by wenfang.shen on 2022/10/12
 */
@Data
public class TuiASiteReqBean {
    /*N		site 在 SSP 的唯一标识 ID*/
    private String id;
    /*N		site 名称*/
    private String name;
    /*N		当前页面 url*/
    private String page;
    /*N		来源页面 url*/
    private String ref;

}
