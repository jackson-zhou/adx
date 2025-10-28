package com.dezhong.adx.rtb.manager.kuaishou.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl
 * @date 2022/5/23 14:46
 */
@Data
@NoArgsConstructor
@Builder
@AllArgsConstructor
public class KuaiShouAppInfoBeanReq {
    /**
     * 媒体 app id 唯一标识，由快手平台分配
     */
    private String appId;
    /**
     * 媒体名称
     */
    private String name;
    /**
     * 媒体包名
     */
    private String packageName;
    /**
     * 媒体自身版本号
     */
    private String version;
}
