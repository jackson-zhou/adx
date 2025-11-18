package com.dezhong.adx.rtb.manager.xzwx.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/10/16 14:12.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XzwxAdDeviceReq {
    /**
     * 1.手机（含 iTouch）
     *
     * 2.平板
     *
     * 3.智能电视
     *
     * 4.户外屏幕
     */
    private Integer device_type;
    /**
     * 操作系统版本
     */
    private String os_version;

    /**
     * 安卓 API LEVEL
     */
    private String os_api_level;
    /**
     * 设备厂商样例：MEIXU
     */
    private String vendor;
    /**
     * 设备品牌
     */
    private String brand;
    /**
     * 设备型号
     */
    private String model;
    /**
     * 设备型号类型 如"D22AP"
     */
    private String model_type;
    /**
     * 设备屏幕高度
     */
    private Integer screen_height;
    /**
     * 设备屏幕宽度
     */
    private Integer screen_width;
    /**
     * 浏览器 user-agent
     */
    private String ua;
    /**
     * 系统 ua 例如：HUAWEI-TAS-
     * AL00__dhsz__13.5.1__android__android12
     */
    private String sys_ua;
    /**
     * 像素密度
     */
    private Integer ppi;
    /**
     * 用户设备屏幕密度
     */
    private String dpi;
    /**
     * 屏幕尺寸 例:4.7 , 5.5 单位:英寸
     */
    private String screen_size;
    /**
     * 1-竖屏，2-横屏
     */
    private Integer orientation;
}
