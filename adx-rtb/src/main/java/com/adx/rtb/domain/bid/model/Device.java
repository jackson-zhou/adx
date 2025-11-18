package com.adx.rtb.domain.bid.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 设备信息
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Device {
    private String ua; // User-Agent
    private String ip; // IP地址
    private String did; // 设备ID (IMEI)
    private String didmd5; // 设备ID MD5
    private String make; // 设备制造商
    private String model; // 设备型号
    private String os; // 操作系统
    private String osv; // 操作系统版本
    private Integer w; // 屏幕宽度
    private Integer h; // 屏幕高度
    private String oaid; // OAID (安卓设备)
    private String oaidmd5; // OAID MD5
    private String dpid; // Android ID
    private String dpidmd5; // Android ID MD5
    private Integer mem_total; // 内存总量
    private Integer disk_total; // 磁盘总量
    private String time_zone; // 时区
    private Long system_update_sec; // 系统更新时间
    private Long device_start_sec; // 设备启动时间
    private Long system_init_time; // 系统初始化时间
    private String mac; // MAC地址
    private String macmd5; // MAC地址MD5
    private String idfa; // IDFA (iOS设备)
    private String idfv; // IDFV (iOS设备)
    private String language; // 语言
    private String connectiontype; // 连接类型
    private String carrier; // 运营商
    private String devicetype; // 设备类型
    private String orientation; // 屏幕方向
    private String idfamd5; // IDFA MD5
    private Geo geo; // 地理位置

    /**
     * 地理位置信息
     */
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Geo {
        private Double lat; // 纬度
        private Double lon; // 经度
    }
}

