package com.dezhong.adx.rtb.manager.szyd.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author by szl on 2024/1/3 9:55.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SZYDAppReq {
    /**
     * 应⽤标识
     */
    private String id;
    /**
     * 应⽤名称
     */
    private String name;
    /**
     * 应⽤版本
     */
    private String ver;
    /**
     * application bundle 或 package name
     */
    private String bundle;
    /**
     * app 所属类别
     */
    private List<String> cat;
    /**
     * 当前⻚⾯的分类信息标签列表
     */
    private List<String> pagecat;
    /**
     * app 关键字标签列表
     */
    private List<String> keywords;
    /**
     * App 的应⽤商店版本
     */
    private String store_ver;
}
