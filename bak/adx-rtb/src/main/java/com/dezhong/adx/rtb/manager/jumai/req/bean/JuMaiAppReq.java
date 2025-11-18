package com.dezhong.adx.rtb.manager.jumai.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl
 * @date 2022/1/6 16:03
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class JuMaiAppReq {
    /**
     * App 版本号
     */
    private String appver;
    /**
     * App 名称
     */
    private String appname;
    /**
     * App 包名
     */
    private String pkgname;
    /**
     * 广告位宽度
     */
    private Integer w;
    /**
     * 广告位高度
     */
    private Integer h ;
}
