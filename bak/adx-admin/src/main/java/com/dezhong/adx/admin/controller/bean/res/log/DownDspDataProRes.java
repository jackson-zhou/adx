package com.dezhong.adx.admin.controller.bean.res.log;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

/**
 * @author by szl on 2024/1/22 17:03.
 */
@Data
public class DownDspDataProRes {
    @ExcelProperty("描述")
    @ColumnWidth(20)
    private String desc;
    @ExcelProperty("占比类型")
    @ColumnWidth(20)
    private String proType;
    @ExcelProperty("占比")
    @ColumnWidth(20)
    private String proPortion;
    @ExcelProperty("dsp广告位名称")
    @ColumnWidth(20)
    private String dspSlotName;
}
