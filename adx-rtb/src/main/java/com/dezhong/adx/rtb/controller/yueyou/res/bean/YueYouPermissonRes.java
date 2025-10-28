package com.dezhong.adx.rtb.controller.yueyou.res.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/10/25 17:22.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YueYouPermissonRes {
    /**
     * 内容地址 http 地址
     */
    private String url;
    /**
     * 权限名称 例如：应用权限、定位
     * 权限、存储权限等等
     */
    private String name;
    /**
     * 权限内容 url 和 content 至少有一
     * 个
     */
    private String content;
}
