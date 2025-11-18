package com.dezhong.adx.admin.bean;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.NumberFormat;
import lombok.Data;

/**
 * @author by cjf on 2021/10/12.
 */
@Data
public class ChannelReportUploadData {
    @ExcelProperty("时间")
    private String date;
    @ExcelProperty("展示")
    @NumberFormat("0")
    private String showSmt;
    @ExcelProperty("点击")
    @NumberFormat("0")
    private String clkSmt;
    @ExcelProperty("支出")
    @NumberFormat("#.##")
    private String expenditure;
    @ExcelProperty("收入")
    @NumberFormat("#.##")
    private String income;
    @ExcelProperty("广告位编号")
    private Integer slotId;
    @ExcelProperty("应用编号")
    private Integer appId;
    @ExcelProperty("DSP广告位编号")
    private Integer dspSlotId;
    @ExcelProperty("渠道编号")
    private Integer channelId;
    @ExcelProperty("DSP编号")
    private Integer dspId;
}
