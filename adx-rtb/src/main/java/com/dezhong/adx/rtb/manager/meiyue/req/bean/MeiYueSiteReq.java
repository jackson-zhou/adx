package com.dezhong.adx.rtb.manager.meiyue.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/24 11:06.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeiYueSiteReq {
    /**
     * 站点名称
     */
    private String name;
    /**
     * 站点域名
     */
    private String domain;
    /**
     * 展示广告页面 URL
     */
    private String page;
}
