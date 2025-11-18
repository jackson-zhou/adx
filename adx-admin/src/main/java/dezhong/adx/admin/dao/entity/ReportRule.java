package com.dezhong.adx.admin.dao.entity;


import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

import java.io.Serializable;

/**
 * (ReportRule)表实体类
 *
 * @author szl
 * @since 2023-05-31 10:35:31
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("web_report_rule")
@EqualsAndHashCode(callSuper = true)
public class ReportRule extends Model<ReportRule> {
    /** 对于请求的时间 */
    private Integer timeHour;
    /** 总请求数 */
    private Integer reqSum;
    /** Channel编号 */
    private Integer channelId;
    /** DSP编号 */
    private Integer dspId;
    /** 广告位编号 */
    private Integer slotId;
    /** DSP 广告位编号 */
    private Integer dspSlotId;
    /** device_start_sec */
    private Integer deviceStartSec;
    /** device_name_md5 */
    private Integer deviceNameMd5;
    /** hardware_machine */
    private Integer hardwareMachine;
    /** physical_memory_byte */
    private Integer physicalMemoryByte;
    /** harddisk_size_byte */
    private Integer harddiskSizeByte;
    /** system_update_sec */
    private Integer systemUpdateSec;
    /** hardware_model */
    private Integer hardwareModel;
    /** country */
    private Integer country;
    /** language */
    private Integer language;
    /** time_zone */
    private Integer timeZone;
    /** manggo_idfv */
    private Integer mangoIdfv;
    /** manggo_cpu_num */
    private Integer mangoCpuNum;
    /** 标记（0：未聚合数据，1：已聚合数据，2：全聚合数据） */
    private Integer mark;

}

