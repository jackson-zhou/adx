package com.dezhong.adx.rtb.manager.leyi.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * <p>
 *
 * @version v.1.0.0
 * @author: Szl
 * @date: 2023/02/13 10:33
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LeYiExtReq {
    /**
     * (广点通 lOS)设备启动时间
     * (秒) .
     */
    private String device_start_sec;
    /**
     * (广点通 IOS)国家
     */
    private String country;
    /**
     * (广点通 IOS)语言
     */
    private String language;
    /**
     * ( 广点通 IOS) 设备名称的
     * MD5 值
     */
    private String device_name_md5;
    /**
     * (广点通 IOS)设备machine
     */
    private String hardware_machine;
    /**
     * (广点通 IOS)物理内存
     */
    private String physical_memory_byte;
    /**
     * (广点通 IOS)硬盘大小
     */
    private String harddisk_size_byte;
    /**
     * (广点通 IOS)系统更新时间
     */
    private String system_update_sec;
    /**
     * (广点通 IOS)时区，
     */
    private String time_zone;
    /**
     * (华为设备) HMS Core 版本
     * 号
     */
    private String hms_version;
    /**
     * (华为设备)应用市场版本号
     */
    private String hms_agversion;
    /**
     * 系统编译时间，精确到毫秒
     */
    private String compiling_time;
    /**
     * ROM 版本号(OriginOS ，
     * colorOS, MIUI 等ROM 版本号)
     */
    private String rom_version;
    /**
     * 开机时长，精确到毫秒
     */
    private String elapse_time;
}
