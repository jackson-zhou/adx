package com.dezhong.adx.rtb.manager.youxuan.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author Szl Create on 2022/10/07 14:15
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YouXuanReq {
    /**
     * application bundle 或package name
     */
    private String bundle;
    /**
     * 应用名
     */
    private String name;
    /**
     * app的版本号
     */
    private String version;
    /**
     * 应用商店版本号，vivo预算时候可能需要
     */
    private String appstoreversion;
    /**
     * app 所属类别
     */
    private List<String> cat;
    /**
     * app 关键字标签
     */
    private List<String> keywords;
    /**
     * 当前页面的分类信息标签列表，参照open-
     * RTBv2.5 list 5.1
     */
    private List<String> pagecat;
}
