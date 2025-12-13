package com.dezhong.adx.rtb.manager.sanliuling.res.bean;

import lombok.Data;

/**
 * Download Object - 下载对象详述
 * ▼ 3.10 Download Object详述
 */
@Data
public class SanliulingDownloadObjectRes {
    
    /**
     * 下载类应用的md5值
     * 类型：String
     * 必填：Y
     */
    private String md5;
    
    /**
     * 下载类应用的下载地址,应支持http 302,307跳转
     * 类型：String
     * 必填：Y
     */
    private String url;
    
    /**
     * 下载类应用的包名
     * 类型：String
     * 必填：Y
     */
    private String package_name;
    
    /**
     * 下载类应用的大小
     * 类型：int32
     * 必填：N
     */
    private Integer size;
    
    /**
     * 应用版本
     * 类型：String
     * 必填：N
     */
    private String app_version;
    
    /**
     * 应用版本代码
     * 类型：int32
     * 必填：N
     */
    private Integer app_version_code;
    
    /**
     * 是否静默安装，默认false
     * 类型：bool
     * 必填：N
     */
    private Boolean install_silence = false;
    
    /**
     * 是否自动打开，默认false
     * 类型：bool
     * 必填：N
     */
    private Boolean open_silence = false;
    
    /**
     * 下载类型: 默认0
     * 0: 默认下载(落地页直接下载)
     * 1: 跳转后再下载(落地页跳转到中间页 之后再下载)
     * 类型：int32
     * 必填：N
     */
    private Integer down_type = 0;
    
    /**
     * 应用名称
     * 类型：String
     * 必填：N
     */
    private String app_name;
    
    /**
     * 应用开发者
     * 类型：String
     * 必填：N
     */
    private String author;
    
    /**
     * 权限列表
     * 类型：String
     * 必填：N
     */
    private String app_permissions;
    
    /**
     * 权限链接
     * 类型：String
     * 必填：N
     */
    private String permission_url;
    
    /**
     * 隐私链接
     * 类型：String
     * 必填：N
     */
    private String privacy_url;
    
    /**
     * 功能介绍
     * 类型：String
     * 必填：N
     */
    private String function_desc_url;
    
    /**
     * 使用年纪
     * 类型：int32
     * 必填：N
     * 示例：18
     */
    private Integer suitable_age;
    
    /**
     * 应用备案主体
     * 类型：string
     * 必填：N
     */
    private String icp_entity;
    
    /**
     * 应用备案号
     * 类型：string
     * 必填：N
     */
    private String icp_number;
    
    /**
     * 应用更新时间
     * 类型：int32
     * 必填：N
     */
    private Integer update_time;
}