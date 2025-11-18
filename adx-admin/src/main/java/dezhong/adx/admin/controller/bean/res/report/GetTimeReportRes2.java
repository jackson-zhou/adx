package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigInteger;

/**
 * @author by cjf on 2021/10/08.
 */

@Data
public class GetTimeReportRes2 {
    @ApiModelProperty(value = "报告时间")
    private String reportTime;
    @ApiModelProperty(value = "请求数")
    private BigInteger reqSmt;
    @ApiModelProperty(value = "填充数")
    private BigInteger resSmt;
    @ApiModelProperty(value = "填充率")
    private Double fillingRate;
    @ApiModelProperty(value = "去重展示数")
    private BigInteger uniShowSmt;
    @ApiModelProperty(value = "去重点击数")
    private BigInteger uniClkSmt;
    @ApiModelProperty(value = "点击率")
    private Double clickRate;
    @ApiModelProperty(value = "ecpm均价")
    private Double ecpmAverage;
    @ApiModelProperty("收入")
    private Double winPrice;

}
