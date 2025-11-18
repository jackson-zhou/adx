package com.dezhong.adx.admin.controller.bean.res.report;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;

/**
 * @author Szl
 * @date 2022/2/23 19:22
 */
@Data
public class DownConfigureTrafficInBatchesRes {
    @ExcelProperty("渠道广告编号")
    @ColumnWidth(20)
    private Integer slotId;

    @ExcelProperty("预算广告编号")
    @ColumnWidth(20)
    private Integer dspSlotId;

    @ExcelProperty("渠道价格 注意：（必须整型如：1.58ecpm 需乘以100 1.58*100=158）")
    @ColumnWidth(20)
    private Integer channelBidfloor;

    @ExcelProperty("流量类型：1 - 限制展示，2 - 限制请求")
    @ColumnWidth(20)
    private Integer flowType;

    @ExcelProperty("流量大小值")
    @ColumnWidth(20)
    private Integer flowSize;

    @ExcelProperty("利润率 10代表 10% 20代表 20%")
    private Integer profitRate;

    @ExcelProperty("开始时间如：2022-02-23")
    @ColumnWidth(20)
    private String startTime;

    @ExcelProperty("结束时间如：2025-02-17")
    @ColumnWidth(20)
    private String endTime;
}
