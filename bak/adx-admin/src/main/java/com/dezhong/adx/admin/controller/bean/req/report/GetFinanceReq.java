package com.dezhong.adx.admin.controller.bean.req.report;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * @author by szl on 2023/8/10 15:11.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class GetFinanceReq extends PageReq {
    @ApiModelProperty("（必填）开始时间 格式 yyyyMM")
    private Integer startTime;
    @ApiModelProperty("（必填）结束时间 格式 yyyyMM")
    private Integer endTime;
    @ApiModelProperty("主体唯一编号")
    private Integer subjectId;
    @ApiModelProperty("公司名称")
    private String corporateName;
    @ApiModelProperty("是否到票：（0-是，1-否）")
    private Integer isTicket;
    @ApiModelProperty("是否支付：（0-是，1-否）")
    private Integer isPayment;
    @ApiModelProperty("发票内容：（0-信息服务费，1-广告发布费，2-技术服务费，3-其他费用）")
    private Integer invoiceContent;
    @ApiModelProperty("业务月份")
    private Integer businessMonth;
}
