package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * @author by cjf on 2024/05/17.
 */
@Data
public class BaseReportCpaRes {
    @ApiModelProperty(value = "报告时间")
    private String reportTime;
    @ApiModelProperty(value = "请求数")
    private BigInteger reqSmt;
    @ApiModelProperty(value = "填充数")
    private BigInteger resSmt;
    @ApiModelProperty(value = "展示数")
    private BigInteger showSmt;
    @ApiModelProperty(value = "去重展示数")
    private BigInteger uniShowSmt;
    @ApiModelProperty("展示率")
    private Double showRat;
    @ApiModelProperty(value = "点击数")
    private BigInteger clkSmt;
    @ApiModelProperty(value = "去重点击数")
    private BigInteger uniClkSmt;
    @ApiModelProperty(value = "点击率")
    private Double clickRate;
    @ApiModelProperty(value = "激活")
    private BigInteger activate;
    @ApiModelProperty(value = "唤起")
    private BigInteger evoke;
    @ApiModelProperty(value = "登录")
    private BigInteger login;
    @ApiModelProperty(value = "注册")
    private BigInteger register;
    @ApiModelProperty(value = "付费")
    private BigInteger payment;
    @ApiModelProperty(value = "获客")
    private BigInteger customerAcquisition;
    @ApiModelProperty(value = "次留")
    private BigInteger nextStay;
    @ApiModelProperty(value = "访问")
    private BigInteger visits;
    @ApiModelProperty(value = "认证")
    private BigInteger authentication;
    @ApiModelProperty(value = "下单")
    private BigInteger placeOrder;
    @ApiModelProperty(value = "完单")
    private BigInteger finishTheOrder;
    @ApiModelProperty("支出")
    private BigDecimal basePrice;
    //@ApiModelProperty("收入")
    //private BigDecimal winPrice;

}
