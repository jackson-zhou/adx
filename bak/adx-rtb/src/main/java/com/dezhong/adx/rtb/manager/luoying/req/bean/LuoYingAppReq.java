package com.dezhong.adx.rtb.manager.luoying.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2024/3/11 15:57.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LuoYingAppReq {
    /**
     * 应用包名
     */
    private String bundle;
    /**
     * 应用名称
     */
    private String app_name;
    /**
     * 应用版本
     */
    private String app_version;
    /**
     * 是否支持Deeplink, 1:支持 0：不支持
     */
    private Integer dpt;
}
