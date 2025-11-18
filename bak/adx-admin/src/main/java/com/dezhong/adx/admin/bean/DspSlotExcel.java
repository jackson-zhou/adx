package com.dezhong.adx.admin.bean;


import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/11 18:43
 */
@Data
public class DspSlotExcel {
    @ExcelProperty("广告位Code")
    private String dspSlotCode;
    @ExcelProperty("DSP编号")
    private Integer dspId;
    @ExcelProperty("广告位类型")
    private String slotType;
    @ExcelProperty("广告位名称")
    private String dspSlotName;

    @ExcelProperty("预算类型")
    private String billingType;
    @ExcelProperty("合作模式")
    private String settlementType;
    @ExcelProperty("CPM价格(必须固价)")
    private String cpmPrice;
    @ExcelProperty("扩展字段")
    private String dspSlotExt;

    @ExcelProperty("标签")
    private String tag;

    @ExcelProperty("DSP应用名称")
    private String appName;

    @ExcelProperty("DSP应用包名")
    private String appBundle;

    @ExcelProperty("DSP应用版本")
    private String appVer;


}
