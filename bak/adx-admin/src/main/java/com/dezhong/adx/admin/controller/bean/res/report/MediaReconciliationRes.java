package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * Created by Szl on 2021/10/28 12:05
 */
@Data
public class MediaReconciliationRes {
    @ApiModelProperty("唯一编号")
    private Integer reportId;

    @ApiModelProperty("渠道编号")
    private Integer channelId;

    @ApiModelProperty("日期")
    private Integer reportDate;

    @ApiModelProperty("展示数")
    private Integer showSmtExpected;

    @ApiModelProperty("点击数")
    private Integer clkSmtExpected;

    @ApiModelProperty("结算金额")
    private BigDecimal expensesExpected;

    @ApiModelProperty("对账状态（0-已对账，1-部分对账，2-未对张")
    private Integer isRight;

    @ApiModelProperty("是否结算（0-已结算，1-未结算）")
    private Integer isAccount;

    @ApiModelProperty("开票状态 （0-已开票，1-未开票）")
    private Integer isTicket;

    @ApiModelProperty("下载票据的路径")
    private String ticketUrl;
}
