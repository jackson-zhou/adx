package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.math.BigInteger;

/**
 * @author by szl on 2023/8/10 17:25.
 */
@Data
public class GetFinanceRes {
    @ApiModelProperty("唯一id")
    private Integer reportId;
    @ApiModelProperty("公司名称")
    private String corporateName;
    @ApiModelProperty("账单金额")
    private BigDecimal billAmount;
    @ApiModelProperty("未出金额")
    private BigDecimal outstandingAmount;
    @ApiModelProperty("是否到票：（0-是，1-否）")
    private Integer isTicket;
    @ApiModelProperty("是否支付：（0-是，1-否）")
    private Integer isPayment;
    @ApiModelProperty("支付日期 yyyyMMdd")
    private Integer paymentDate;
    @ApiModelProperty("付款主体id")
    private Integer subjectId;
    @ApiModelProperty("付款主体名称")
    private String subjectName;
    @ApiModelProperty("发票日期 yyyyMMdd")
    private Integer invoiceDate;
    @ApiModelProperty("发票号码")
    private String invoiceNumber;
    @ApiModelProperty("发票内容：（0-信息服务费，1-广告发布费，2-技术服务费，3-其他费用）")
    private String invoiceContent;
    @ApiModelProperty("付款金额")
    private BigDecimal payment;
    @ApiModelProperty("发票金额")
    private BigDecimal invoiceValue;
    @ApiModelProperty("业务月份")
    private Integer businessMonth;
    @ApiModelProperty("备注")
    private String remark;
}
