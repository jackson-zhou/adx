package com.dezhong.adx.rtb.controller.fangge.req.bean;

import lombok.Data;

/**
 * @author by szl on 2024/3/13 17:39.
 */
@Data
public class FangGeSiteReq {
    /**
     * 站点名称
     */
    private String name;
    /**
     * 站点域名
     */
    private String domain;
    /**
     * 当前站点⻚⾯url
     */
    private String page;
    /**
     * Referrer
     */
    private String ref;
}
