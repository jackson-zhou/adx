package com.dezhong.adx.rtb.manager.yiguang.res.bean;

import com.dezhong.adx.rtb.manager.yiguang.YiGuangParamAdapter;
import lombok.Data;

import java.util.List;

/**
 * @author by szl on 2023/11/8 10:48.
 */
@Data
public class YiGuangDownloadAppRes {
    /**
     * 应用名称
     */
    private String name;
    /**
     * 应用下载地址,action =2 时该字段必有值
     */
    private String downloadUrl;
    /**
     * 应用包名
     */
    private String packageName;
    /**
     * 应用版本号
     */
    private String version;
    /**
     * 应用大小，单位 KB，下载类需要
     */
    private Integer size;
    /**
     * 应用 logo，详见Image 对象
     */
    private YiGuangImageRes logo;
    /**
     * 应用介绍
     */
    private String intro;
    /**
     * 应用开发者
     */
    private String developer;
    /**
     * 应用隐私协议
     */
    private String privacy;
    /**
     * 应用隐私协议链接
     */
    private String privacyUrl;
    /**
     * 应用隐私权限列表，详见 Permission 对象
     */
    private List<YiGuangParamAdapter> permissions;
    /**
     * 应用隐私权限 Url
     */
    private String permissionUrl;
    /**
     * 产品功能介绍
     */
    private String functionDesc;
}
