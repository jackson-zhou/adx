package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * Created by Szl on 2021/10/18 15:39
 */
@Data
public class GetReportChannelRes {
    @ApiModelProperty("广告编号")
    private Integer slotId;
    @ApiModelProperty("广告名称")
    private String slotName;
    @ApiModelProperty("日期")
    private Integer reportDate;
    @ApiModelProperty("展示数")
    private Integer showSmt;
    @ApiModelProperty("下载数 或 点击数")
    private Integer clkSmt;
    @ApiModelProperty("收入")
    private BigDecimal income;
    @ApiModelProperty("下载单价")
    private BigDecimal downPrice;

}
