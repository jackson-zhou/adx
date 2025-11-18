package com.dezhong.adx.admin.controller.bean.res.report;

import com.alibaba.fastjson.annotation.JSONField;
import com.dezhong.adx.admin.controller.bean.res.slot.GetDspBudget;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

/**
 * Created by Szl on 2021/10/15 15:08
 *
 * @author Hasee
 */
@Data
public class GetKnotDataRes {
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

    @ApiModelProperty("渠道")
    private String channelName;

    @ApiModelProperty("广告位编号")
    private Integer slotId;

    @ApiModelProperty("广告位名称")
    private String slotName;

    @ApiModelProperty("dsp广告名称")
    private Integer dspSlotId;

    @ApiModelProperty("DSP名称")
    private String dspName;

    @ApiModelProperty("DSP 广告位名称")
    private String dspSlotName;

    @ApiModelProperty("DSP 广告位Code")
    private String dspSlotCode;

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

    @ApiModelProperty("展示 0-展示 1-不展示")
    private Integer isShow;

    @ApiModelProperty("广告结算方式 0-固价 ，1-分成，2-RTB竞价")
    private Integer settlementType;

    @ApiModelProperty("广告低价")
    private String lowPrice;

    @ApiModelProperty("设置/展示者")
    private String setShowName;

    @ApiModelProperty("设置/展示时间")
    private String setShowTime;

    @ApiModelProperty("导入数据者")
    private String importerName;

    @ApiModelProperty("导入数据时间")
    private String importerTime;

    /** 将此字段隐藏 */
    @JSONField(serialize = false)
    private String budget;

    @ApiModelProperty("包含预算集合")
    private List<GetDspBudget> budgetNameIdList;

    @ApiModelProperty("利润")
    private BigDecimal profit;

    @ApiModelProperty(value = "利润率")
    private BigDecimal profitRate;


    @ApiModelProperty("预期利润")
    private BigDecimal profitExpected;

    @ApiModelProperty(value = "预期利润率")
    private BigDecimal profitRateExpected;



//    @ApiModelProperty("时间")
//    private Integer reportDate;
//
//    @ApiModelProperty("广告位Id 此处为多选条件等")
//    private Integer slotId;
//
//    @ApiModelProperty("广告名称")
//    private String slotName;
//
//    @ApiModelProperty("应用名称")
//    private String appName;
//
//    @ApiModelProperty("渠道名称")
//    private String channelName;
//
//    @ApiModelProperty("展示数这个是正式数不可修改等")
//    private Integer showSmt;
//
//    @ApiModelProperty("展示数预期 预期可进行修改等一些列操作")
//    private Integer showSmtExpected;
//
//    @ApiModelProperty("点击数这个是正式数不可修改等")
//    private Integer clkSmt;
//
//    @ApiModelProperty("点击数预期 预期可进行修改等一些列操作")
//    private Integer clkSmtExpected;
//
//    @ApiModelProperty("下载数这个是正式数不可修改等")
//    private Integer downSmt;
//
//    @ApiModelProperty("下载数预期 预期可进行修改等一些列操作")
//    private Integer downSmtExpected;
//
//    @ApiModelProperty("支出这个是正式数不可修改等")
//    private BigDecimal expenses;
//
//    @ApiModelProperty("支出预期 预期可进行修改等一些列操作")
//    private BigDecimal expensesExpected;
//
//    @ApiModelProperty("是否展示（1-是 0-否）")
//    private Integer isShow;
}
