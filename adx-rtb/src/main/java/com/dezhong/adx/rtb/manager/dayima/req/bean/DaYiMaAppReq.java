package com.dezhong.adx.rtb.manager.dayima.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author Szl
 * @date 2022/4/24 14:55
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DaYiMaAppReq {
    /**
     * app唯一标识，由yoloho分配给媒体
     */
    private String appid;
    /**
     * app名称
     */
    private String name;
    /**
     * app包名
     */
    private String bundle;
    /**
     * app版本号
     */
    private Integer ver;
    /**
     * 自定义参数
     */
    private String ext;
}
