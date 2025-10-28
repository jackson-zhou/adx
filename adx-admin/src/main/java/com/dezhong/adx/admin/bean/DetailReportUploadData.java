package com.dezhong.adx.admin.bean;

import com.alibaba.excel.annotation.format.NumberFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/20 15:34
 */
@Data
public class DetailReportUploadData {
    @ApiModelProperty("编号")
    private Integer reportId;

    @ApiModelProperty("广告位Id 此处为多选条件等")
    private Integer slotId;

    @ApiModelProperty("渠道编号")
    private Integer channelId;

    @ApiModelProperty("时间")
    private Integer reportDate;

    @ApiModelProperty("广告名称")
    private String slotName;

    @ApiModelProperty("渠道名称")
    private String channelName;

    @ApiModelProperty("展示数")
    @NumberFormat("0")
    private Integer showSmtExpected;

    @ApiModelProperty("点击数")
    @NumberFormat("0")
    private Integer clkSmtExpected;

//    @ApiModelProperty("下载数")
//    @NumberFormat("0")
//    private Integer downSmtExpected;

    @ApiModelProperty("支出")
    @NumberFormat("#.##")
    private String expensesExpected;

    @ApiModelProperty("备注")
    private String remark;
}
