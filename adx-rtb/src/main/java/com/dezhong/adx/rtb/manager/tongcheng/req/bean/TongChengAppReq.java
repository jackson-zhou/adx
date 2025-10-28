package com.dezhong.adx.rtb.manager.tongcheng.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/2/6 19:56.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TongChengAppReq {
    /**
     * 应用名
     */
    private String appName;
    /**
     * 包名
     */
    private String packageName;
    /**
     * app版本号
     */
    private String version;
}
