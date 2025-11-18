package com.dezhong.adx.admin.controller.bean.res.report;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author by szl on 2023/5/31 17:10.
 */
@Data
public class GetReportRuleListRes {
    @ApiModelProperty("对于请求的时间")
    @ExcelProperty("请求时间")
    @ColumnWidth(10)
    private String timeHour;

    @ApiModelProperty("Channel名称")
    @ExcelProperty("Channel名称")
    @ColumnWidth(10)
    private String channelName;

    @ApiModelProperty("DSP名称")
    @ExcelProperty("DSP名称")
    @ColumnWidth(10)
    private String dspName;

    @ApiModelProperty("广告位名称")
    @ExcelProperty("广告位名称")
    @ColumnWidth(30)
    private String slotName;

    @ApiModelProperty("DSP 广告位名称")
    @ExcelProperty("DSP 广告位名称")
    @ColumnWidth(30)
    private String dspSlotName;

    @ApiModelProperty("device_start_sec 字段百分比")
    @ExcelProperty("dss（%）")
    @ColumnWidth(10)
    private String deviceStartSec;

    @ApiModelProperty("device_name_md5  字段百分比")
    @ExcelProperty("dnm（%）")
    @ColumnWidth(10)
    private String deviceNameMd5;

    @ApiModelProperty("hardware_machine  字段百分比")
    @ExcelProperty("hm（%）")
    @ColumnWidth(10)
    private String hardwareMachine;

    @ApiModelProperty("physical_memory_byte  字段百分比")
    @ExcelProperty("pmb（%）")
    @ColumnWidth(10)
    private String physicalMemoryByte;

    @ApiModelProperty("harddisk_size_byte  字段百分比")
    @ExcelProperty("hsb（%）")
    @ColumnWidth(10)
    private String harddiskSizeByte;

    @ApiModelProperty("system_update_sec  字段百分比")
    @ExcelProperty("sus（%）")
    @ColumnWidth(10)
    private String systemUpdateSec;

    @ApiModelProperty("hardware_model  字段百分比")
    @ExcelProperty("h-model（%）")
    @ColumnWidth(10)
    private String hardwareModel;

    @ApiModelProperty("country  字段百分比")
    @ExcelProperty("country（%）")
    @ColumnWidth(10)
    private String country;

    @ApiModelProperty("language  字段百分比")
    @ExcelProperty("language（%）")
    @ColumnWidth(10)
    private String language;

    @ApiModelProperty("time-zone  字段百分比")
    @ExcelProperty("time-zone（%）")
    @ColumnWidth(10)
    private String timeZone;

    @ApiModelProperty("manggo_idfv  字段百分比")
    @ExcelProperty("manggo_idfv（%）")
    @ColumnWidth(10)
    private String mangoIdfv;

    @ApiModelProperty("manggo_cpu_num  字段百分比")
    @ExcelProperty("manggo_cpu_num（%）")
    @ColumnWidth(10)
    private String mangoCpuNum;
}
