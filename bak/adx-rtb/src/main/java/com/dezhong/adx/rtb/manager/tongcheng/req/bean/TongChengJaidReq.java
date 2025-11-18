package com.dezhong.adx.rtb.manager.tongcheng.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/2/6 19:46.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TongChengJaidReq {
    /**
     * 操作系统版本
     */
    private String osv;
    /**
     * 系统更新时间，单位：秒（保留6位小数）示例："1595214620.383940"
     */
    private String osupdatetime;
    /**
     * 硬件型号
     */
    private String hwmodel;
    /**
     * md5后的设备名称
     */
    private String hwname;
    /**
     * 系统型号
     */
    private String hwmachine;
    /**
     * 运营商名称，取值mobile:中国移动，unicom:联通， telecom：电信
     */
    private String carrier;
    /**
     * 表示浏览器语言，使用 ISO-639标准
     */
    private String language;
    /**
     * 国家代码
     */
    private String countrycode;
    /**
     * 系统内存
     */
    private String sysmemory;
    /**
     * 硬盘容量
     */
    private String sysdisksize;
    /**
     * 时区 示例："28800"
     */
    private String timeZone;
    /**
     * 设备启动时间，单位：秒（保留整数）示例："1600607106"
     */
    private String deviceStartSec;
}
