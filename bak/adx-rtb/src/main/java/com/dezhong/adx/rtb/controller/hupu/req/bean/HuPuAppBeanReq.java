package com.dezhong.adx.rtb.controller.hupu.req.bean;

import lombok.Data;

/**
 * @author by cjf on 2022/01/11.
 */
@Data
public class HuPuAppBeanReq {

    /** App的名称，一般是"虎扑App" */
    private String name;
    /** 应用包名 */
    private String bundle;
    /** 应用内容的详细信息 */
    private String content;
    /** 应用的版本 */
    private String version;
}
