package com.dezhong.adx.rtb.manager.wangxiang.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/12/28 10:22.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WangXiangAppReq {
    /**
     * App名称
     */
    private String name;
    /**
     * 版本号
     */
    private String ver;
    /**
     * 应用id,安卓传包名，ios传bundleid
     */
    private String bundle;
    /**
     * 网站信息
     */
    private Object content;
    /**
     * 扩展字段
     */
    private String ext;
}
