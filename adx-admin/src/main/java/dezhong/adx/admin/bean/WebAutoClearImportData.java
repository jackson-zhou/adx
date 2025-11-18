package com.dezhong.adx.admin.bean;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.NumberFormat;
import com.alibaba.excel.metadata.data.CellData;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by zby
 * @author zby
 */
@Data
public class WebAutoClearImportData {
    @ExcelProperty("时间")
    private String reportDate;
    @ExcelProperty("DSP编号")
    private Integer dspId;
    @ExcelProperty("DSP广告位编号")
    private Integer dspSlotId;
    @ExcelProperty("广告位总展示数")
    private Integer showSmt;
    @ExcelProperty("点击数")
    private Integer clkSmt;
    @ExcelProperty("DSP广告位总收入(单位:元)")
    private String income;
}
