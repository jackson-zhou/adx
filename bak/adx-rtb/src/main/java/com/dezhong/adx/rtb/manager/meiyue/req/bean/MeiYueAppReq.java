package com.dezhong.adx.rtb.manager.meiyue.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/24 11:29.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeiYueAppReq {
    /**
     * app 名称
     */
    private String name;
    /**
     * app 包名
     */
    private String bundle;
    /**
     * 版本
     */
    private String ver;
    /**
     * App id
     */
    private String id;
}
