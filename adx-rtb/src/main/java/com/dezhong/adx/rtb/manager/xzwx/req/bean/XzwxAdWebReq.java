package com.dezhong.adx.rtb.manager.xzwx.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/10/16 12:24.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XzwxAdWebReq {
    /**
     * 否（H5 必填）	当前站点的域名
     */
    private String domain;
    /**
     * 否（H5 必填）	当前站点的 url
     */
    private String url;
}
