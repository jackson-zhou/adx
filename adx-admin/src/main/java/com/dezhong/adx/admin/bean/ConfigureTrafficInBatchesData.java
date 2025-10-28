package com.dezhong.adx.admin.bean;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

/**
 * @author Szl
 * @date 2022/2/23 16:19
 */
@Data
public class ConfigureTrafficInBatchesData {
    @ExcelProperty("渠道广告编号")
    private Integer slotId;

    @ExcelProperty("预算广告编号")
    private Integer dspSlotId;

    @ExcelProperty("渠道价格 注意：（必须整型如：1.58ecpm 需乘以100 1.58*100=158）")
    private Integer channelBidfloor;

    @ExcelProperty("流量类型：1 - 限制展示，2 - 限制请求")
    private Integer flowType;

    @ExcelProperty("流量大小值")
    private Integer flowSize;

    @ExcelProperty("利润率 10代表 10% 20代表 20%")
    private Integer profitRate;

    @ExcelProperty("开始时间如：2022-02-23")
    private String startTime;

    @ExcelProperty("结束时间如：2025-02-17")
    private String endTime;
}
