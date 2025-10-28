package com.dezhong.adx.rtb.manager.meitu.res.bean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * @author by szl on 2023/1/9 11:45.
 */
@Data
public class MeiTuAppRes {
    /**
     * 所属操作系统，0-未知；1-安卓；2-iOS；3-windows
     */
    private Integer os_type;
    /**
     * 应用名称
     */
    private String name;
    /**
     * 应用包名
     */
    @JSONField(name = "package")
    private String packagex;
    /**
     * 应用版本
     */
    private String version;
    /**
     * 下载地址
     */
    private String download_url;

    private MeiTuAppPermissionRes app_permission;

    /**
     * 隐私协议地址
     */
    private String app_privacy_policy_url;
    /**
     * 应用开发者
     */
    private String app_developer;
    /**
     * icon地址
     */
    private String app_icon_url;
    /**
     * 应用大小
     */
    private String app_size;
}
