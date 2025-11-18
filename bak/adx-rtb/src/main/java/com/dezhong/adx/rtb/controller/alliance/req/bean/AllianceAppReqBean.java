package com.dezhong.adx.rtb.controller.alliance.req.bean;

import lombok.Data;

/**
 * @author by cjf on 2021/04/04.
 */
@Data
public class AllianceAppReqBean {

    /** 应用 id，由平台提供 */
    private String id;
    /** 应用名称 */
    private String name;
    /** 包名 */
    private String bundle;
    /** 应用版本 */
    private String ver;
}
