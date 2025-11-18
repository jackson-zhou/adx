package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigInteger;

/**
 * @author Szl
 * @date 2022/3/17 17:46
 */
@Data
public class SynchronizeCollectRes {
    @ApiModelProperty("日期")
    private Integer reportDate;

    @ApiModelProperty("渠道编号")
    private Integer channelId;

    @ApiModelProperty("是否结算（0-已付款，1-不通过，2-待审核/审核中，3-待提现/申请提现）")
    private Integer settleWay;

    @ApiModelProperty("已结算展示数")
    private Integer alreadyShowSmt;

    @ApiModelProperty("已结算点击/下载数")
    private Integer alreadyClkSmt;

    @ApiModelProperty("已结算金额")
    private BigInteger alreadyExpenses;

    @ApiModelProperty("待结算展示数")
    private Integer awaitShowSmt;

    @ApiModelProperty("待结算点击/下载数")
    private Integer awaitClkSmt;

    @ApiModelProperty("待结算金额")
    private BigInteger awaitExpenses;
}
