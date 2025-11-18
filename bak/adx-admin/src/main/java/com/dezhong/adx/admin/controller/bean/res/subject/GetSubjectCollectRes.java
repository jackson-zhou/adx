package com.dezhong.adx.admin.controller.bean.res.subject;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author by szl on 2023/7/25 16:23.
 */
@Data
public class GetSubjectCollectRes {
    @ApiModelProperty("主体名称")
    private String subjectName;
    @ApiModelProperty("预算名称")
    private String dspName;
    @ApiModelProperty("唯一编号")
    private Integer reportId;
    @ApiModelProperty("生成日期")
    private Integer timeHour;
    @ApiModelProperty("有效展示数")
    private Integer uniShowSmt;
    @ApiModelProperty("有效点击量")
    private Integer uniClkSmt;
    @ApiModelProperty("待计算收入")
    private BigDecimal awaitIncome;
    @ApiModelProperty("已结算收入")
    private BigDecimal alreadyIncome;
    @ApiModelProperty("回款日期")
    private Integer paymentDate;
    @ApiModelProperty("发票金额")
    private BigDecimal invoicingIncome;
    @ApiModelProperty("发票主体Id")
    private Integer invoicingSubject;
    @ApiModelProperty("发票主体名称")
    private String invoicingSubjectName;
    @ApiModelProperty("是否开票（0：是，1：否）")
    private Integer isInvoicing;
    @ApiModelProperty("备注")
    private String remark;
    @ApiModelProperty("财务是否确认次订单（0：是，1：否）")
    private Integer isConfirm;
    @ApiModelProperty("结算状态：（0：已结算，1：部分结算，2：未结算）")
    private Integer collectStatus;
    @ApiModelProperty("发票类型：（0：信息服务费，1：广告发布费，2：技术服务费）")
    private Integer invoiceType;
    @ApiModelProperty("广告主主体曾用名")
    private String formerName;
}
