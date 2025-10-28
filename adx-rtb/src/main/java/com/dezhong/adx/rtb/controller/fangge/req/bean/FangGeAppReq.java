package com.dezhong.adx.rtb.controller.fangge.req.bean;

import lombok.Data;

/**
 * @author by szl on 2024/3/13 17:41.
 */
@Data
public class FangGeAppReq {
    /**
     * appid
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
     * App版本号
     */
    private String version;
}
