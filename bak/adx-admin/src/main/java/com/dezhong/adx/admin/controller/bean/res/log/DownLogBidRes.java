package com.dezhong.adx.admin.controller.bean.res.log;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Szl
 * @date 2022/3/1 12:14
 */
@Data
public class DownLogBidRes {
    @ExcelProperty("时间")
    @ColumnWidth(20)
    private Integer timeHour;
    @ExcelProperty("渠道编号")
    @ColumnWidth(20)
    private Integer channelId;
    @ExcelProperty("渠道名称")
    @ColumnWidth(20)
    private String channelName;
    @ExcelProperty("DSP编号")
    @ColumnWidth(20)
    private Integer dspId;
    @ExcelProperty("DSP名称")
    @ColumnWidth(20)
    private String dspName;
    @ExcelProperty("广告位编号")
    @ColumnWidth(20)
    private Integer slotId;
    @ExcelProperty("广告位名称")
    @ColumnWidth(30)
    private String slotName;
    @ExcelProperty("DSP广告位编号")
    @ColumnWidth(20)
    private Integer dspSlotId;
    @ExcelProperty("DSP广告位名称")
    @ColumnWidth(30)
    private String dspSlotName;
    @ExcelProperty("缺失参数原因")
    @ColumnWidth(30)
    private String reason;
    @ExcelProperty("请求数据")
    @ColumnWidth(30)
    private String reqBody;
    @ExcelProperty("DSP请求数据")
    @ColumnWidth(30)
    private String dspReqBody;
}
