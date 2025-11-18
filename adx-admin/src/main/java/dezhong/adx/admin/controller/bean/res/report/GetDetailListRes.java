package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * Created by Szl on 2021/10/21 14:51
 */
@Data
public class GetDetailListRes {
    @ApiModelProperty("数据唯一编号")
    private Integer reportId;

    @ApiModelProperty("日期")
    private Integer reportDate;

    @ApiModelProperty("渠道编号")
    private Integer channelId;

    @ApiModelProperty("渠道名称")
    private String channelName;

    @ApiModelProperty("广告编号")
    private Integer slotId;

    @ApiModelProperty("广告名称")
    private String slotName;

    @ApiModelProperty("预算编号")
    private Integer dspId;

    @ApiModelProperty("预算名称")
    private String dspName;

    @ApiModelProperty("预算广告编号")
    private Integer dspSlotId;

    @ApiModelProperty("预算广告名称")
    private String dspSlotName;

    @ApiModelProperty("预算广告Code")
    private String dspSlotCode;

    @ApiModelProperty("展示数")
    private Integer showSmt;

    @ApiModelProperty("展示数 预期用于下载修改等")
    private Integer showSmtExpected;

    @ApiModelProperty("点击数")
    private Integer clkSmt;

    @ApiModelProperty("点击数 预期用于下载修改等")
    private Integer clkSmtExpected;

    @ApiModelProperty("结算金额")
    private BigDecimal expenses;

    @ApiModelProperty("结算金额 预期用于下载修改等")
    private BigDecimal expensesExpected;

    @ApiModelProperty("对账状态")
    private Integer isRight;

    @ApiModelProperty("备注")
    private String remark;

    @ApiModelProperty("结算方式(1:CPM,2:CPD,3:CPA)")
    private Integer settleWay;

    @ApiModelProperty("最后操作者")
    private String setShowName;

    @ApiModelProperty("最后操作时间")
    private String setShowTime;
}
