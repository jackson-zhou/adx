package com.dezhong.adx.rtb.manager.puxing.req.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author by szl on 2023/3/27 18:25.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PuXingExtReq {
    /**
     * 推荐，（IOS必填）系统编译时间，精确到毫秒
     */
    private String compiling_time;
    /**
     * 推荐，（IOS必填）国家,使用ISO 3166 1 Alpha 3 中国是 CHN; CN 也行;
     */
    private String country;
    /**
     * 推荐，（IOS必填）设备初始化时间 IOS操作系统必传;秒级时间戳， 小数点后保留 6 位，示例: 1595214620.383940
     */
    private String device_init_sec;
    /**
     * 推荐，（IOS必填）设备启动时间 IOS操作系统必传;秒级时间戳， 小数点后保留 6 位，示例: 1595214620.383940
     */
    private String device_start_sec;
    /**
     * 推荐，（IOS必填）开机时长，程序运行的持续时间，精确到毫秒
     */
    private String elapse_time;
    /**
     * 推荐，（IOS必填）设备machine , 示例：iPhone10,3
     */
    private String hardware_machine;
    /**
     * 否 keychain 持久化 id （ios 选填）
     */
    private String kid;
    /**
     * 否 定位精准度，IOS操作系统必传。0:定位精准，可以获取到小数点4位及以上； 1:定位不准确
     */
    private Integer laccu;
    /**
     * 推荐，（IOS必填）语言,设备的语言设置使用 alpha 2/ISO 639-1 中国是 ZH；zh-CN也行
     */
    private String language;
    /**
     * 推荐，（IOS必填）系统更新时间 IOS操作系统必传;秒级时间戳， 小数点后保留 6 位，示例: 1595214620.383940
     */
    private String system_update_sec;
    /**
     * 否 深度因子 t2 （ios 选填）
     */
    private String t2;
    /**
     * 否 深度因子 t8 （ios 选填）
     */
    private String t8;
    /**
     * 推荐，（IOS必填）时区
     */
    private String time_zone;
}
