package com.dezhong.adx.rtb.manager.pdd.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PddSiteReq {
    /**
     * 在媒体媒体广告平台系统内的 site id
     */
    private String id;
    /**
     * site 名
     */
    private String name;
    /**
     * ref url
     */
    private String ref;
}
