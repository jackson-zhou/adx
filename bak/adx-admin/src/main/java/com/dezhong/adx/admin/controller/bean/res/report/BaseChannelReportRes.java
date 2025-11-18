package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigInteger;

/**
 * 渠道报表基本字段
 *
 * @author by cjf on 2021/08/06.
 */
@Data
public class BaseChannelReportRes {
    @ApiModelProperty(value = "日期")
    private String reportTime;
    @ApiModelProperty("展示数")
    private BigInteger showSmt;
    @ApiModelProperty("点击数")
    private BigInteger clkSmt;
    @ApiModelProperty("点击率")
    private Double clickRate;
    @ApiModelProperty("eCPM")
    private Double ecpm;
    @ApiModelProperty("预计收入")
    private Double income;
}
