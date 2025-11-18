package com.dezhong.adx.rtb.manager.meitu.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/1/9 11:14.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MeiTuAppReq {
    /**
     * 应用 id，美图管理后台获取
     */
    private String id;
    /**
     * 应用名称
     */
    private String name;
    /**
     * 应用包名
     */
    private String package_name;
    /**
     * 应用版本
     */
    private String version;
}
