package com.dezhong.adx.admin.controller.bean.req.subject;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author by szl on 2023/7/25 16:19.
 */
@Data
public class UpdateDspSubjectReq {
    @ApiModelProperty("唯一id")
    private Integer reportId;
    @ApiModelProperty("已结算收入")
    private BigDecimal alreadyIncome;
    @ApiModelProperty("回款日期")
    private Integer paymentDate;
    @ApiModelProperty("发票金额")
    private BigDecimal invoicingIncome;
    @ApiModelProperty("发票主体")
    private Integer invoicingSubject;
    @ApiModelProperty("财务是否确认次订单（0：是，1：否）")
    private Integer isConfirm;
    @ApiModelProperty("是否开票（0：是，1：否）")
    private Integer isInvoicing;
    @ApiModelProperty("备注")
    private String remark;
    @ApiModelProperty("结算状态：（0：已结算，1：部分结算，2：未结算）")
    private Integer collectStatus;
    @ApiModelProperty("发票类型：（0：信息服务费，1：广告发布费，2：技术服务费）")
    private Integer invoiceType;
    @ApiModelProperty("广告主主体曾用名")
    private String formerName;
}
