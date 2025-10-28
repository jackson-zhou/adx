package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * Created by Szl on 2021/10/24 10:24
 */
@Data
public class GetConfluenceListRes {
    @ApiModelProperty("唯一编号")
    private Integer reportId;

    @ApiModelProperty("日期")
    private Integer reportDate;

    @ApiModelProperty("渠道编号")
    private Integer channelId;

    @ApiModelProperty("渠道名称")
    private String channelName;

    @ApiModelProperty("展示数")
    private Integer showSmt;

    @ApiModelProperty("展示数 预期用于修改下载等操作")
    private Integer showSmtExpected;

    @ApiModelProperty("点击数")
    private Integer clkSmt;

    @ApiModelProperty("点击数 预期用于修改下载等操作")
    private Integer clkSmtExpected;

    @ApiModelProperty("金额")
    private BigDecimal expenses;

    @ApiModelProperty("金额 预期用于修改下载等操作")
    private BigDecimal expensesExpected;

    @ApiModelProperty("对账状态 0-已对账 1-部分对账 2-未对账")
    private Integer isRight;

    @ApiModelProperty("是否开票（0-已开票，1-未开票）")
    private Integer isTicket;

    @ApiModelProperty("是否结算（0-已结算，1-未结算）")
    private Integer isAccount;

    @ApiModelProperty("下载票据的路径")
    private String ticketUrl;
}
