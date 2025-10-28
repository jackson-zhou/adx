package com.dezhong.adx.rtb.manager.yiguang.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/10/10 18:05.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class YiGuangDeviceReq {
    /**
     * 阿⾥设备标识
     */
    private String aaid;
    /**
     * 设备相关标识, 相关问题请咨询运营，获取⽅法参考：设备相关标识
     */
    private String boot_mark;
    /**
     * 同上
     */
    private String update_mark;
    /**
     * 部分预算要求提供, 相关问题请咨询运营
     */
    private String paid;
    /**
     * 部分预算要求提供
     */
    private String caid;
    /**
     * 部分预算要求提供
     */
    private String caidVersion;
    /**设备初始化时间 */
    private String init_time;
    /** 系统更新时间 */
    private String upgrade_time;
    /**系统最近一次启动时间 */
    private String boot_time;
    /** 内存大小 单位 byte (部分预算必填) */
    private Long mem_capacity;
    /** 磁盘总空间 byte (部分预算必填) */
    private Long disk_capacity;
    /** CPU 核心数 */
    private Integer cpu_num;
}
