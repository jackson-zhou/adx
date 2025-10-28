package com.dezhong.adx.admin.controller.bean.res.report;

import com.alibaba.fastjson.annotation.JSONField;
import com.dezhong.adx.admin.controller.bean.res.slot.GetDspBudget;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * Created by zby
 *
 * @author Hasee
 */
@Data
public class GetReportLedgerListRes {
    @ApiModelProperty("分类账报表编号")
    private Integer reportId;

    @ApiModelProperty("时间")
    private String reportDate;

    @ApiModelProperty("应用编号")
    private Integer appId;

    @ApiModelProperty("dsp编号")
    private Integer dspId;

    @ApiModelProperty("渠道编号")
    private Integer channelId;

    @ApiModelProperty("广告位编号")
    private Integer slotId;

    @ApiModelProperty("dsp广告名称")
    private Integer dspSlotId;


    @ApiModelProperty("展示")
    private Integer showSmt;

    @ApiModelProperty("预期展示 预期可进行修改等一些列操作")
    private Integer showSmtExpected;

    @ApiModelProperty("点击OR下载")
    private Integer clkSmt;

    @ApiModelProperty("点击OR下载 预期可进行修改等一些列操作")
    private Integer clkSmtExpected;

    @ApiModelProperty("支出")
    private BigDecimal expenses;

    @ApiModelProperty("支出预期 预期可进行修改等一些列操作")
    private BigDecimal expensesExpected;

    @ApiModelProperty("预期支出Ecpm")
    private BigDecimal expensesExpectedEcpm;

    @ApiModelProperty("支出Ecpm")
    private BigDecimal expensesEcpm;

    @ApiModelProperty("收入")
    private BigDecimal income;

    @ApiModelProperty("收入预期 预期可进行修改等一些列操作")
    private BigDecimal incomeExpected;

    @ApiModelProperty("预期收入Ecpm")
    private BigDecimal incomeExpectedEcpm;

    @ApiModelProperty("收入Ecpm")
    private BigDecimal incomeEcpm;

    @ApiModelProperty("当前分成比例")
    private String dividedInto;

    @ApiModelProperty("当前扣量比例")
    private String deduction;

    @ApiModelProperty("展示 0.否  1.是")
    private Integer isShow;

    @ApiModelProperty("广告结算方式 0-固价 ，1-分成，2-RTB竞价")
    private Integer settlementType;

    @ApiModelProperty("广告低价")
    private String lowPrice;

    @ApiModelProperty("导入数据时间")
    private String importerTime;
}
