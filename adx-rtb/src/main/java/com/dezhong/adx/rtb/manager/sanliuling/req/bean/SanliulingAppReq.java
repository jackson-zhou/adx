package com.dezhong.adx.rtb.manager.sanliuling.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SanliulingAppReq {
    /**
     * 应用ID
     * 类型：string
     * 必填：Y
     * 描述：多赢 adx 生成
     * 示例：
     */
    private String app_id;

    /**
     * APP名称
     * 类型：string
     * 必填：N
     * 描述：APP名称
     * 示例：
     */
    private String app_name;

    /**
     * APP包名
     * 类型：string
     * 必填：N
     * 描述：APP包名
     * 示例：
     */
    private String package_name;

    /**
     * APP版本号
     * 类型：string
     * 必填：Y
     * 描述：APP版本号
     * 示例：3.5.6
     */
    private String app_version;

    /**
     * 推荐词、搜索词、关键词
     * 类型：string
     * 必填：N
     * 描述：推荐词、搜索词、关键词，多个词情况下用英文逗号分隔。
     * 示例：wifi,购物
     */
    private String query_word;

    /**
     * 包名列表
     * 类型：List of string
     * 必填：N
     * 描述：应用包名列表
     * 示例：["com.taobao.taobao"]
     */
    private List<String> query_pkgname;
}
