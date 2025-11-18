package com.dezhong.adx.admin.controller.bean.req.subject;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author by szl on 2023/7/25 16:19.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class GetSubjectCollectReq extends PageReq {
    @ApiModelProperty("（必填）开始时间 格式 yyyyMM")
    private Integer startTime;
    @ApiModelProperty("（必填）结束时间 格式 yyyyMM")
    private Integer endTime;
    @ApiModelProperty("主体唯一编号")
    private Integer subjectId;
    @ApiModelProperty("发票主体唯一编号")
    private Integer invoicingSubject;
    @ApiModelProperty("财务是否确认次订单（0：是，1：否）")
    private Integer isConfirm;
    @ApiModelProperty("是否开票（0：是，1：否）")
    private Integer isInvoicing;
    @ApiModelProperty("结算状态：（0：已结算，1：部分结算，2：未结算）")
    private Integer collectStatus;
    @ApiModelProperty("发票类型：（0：信息服务费，1：广告发布费，2：技术服务费）")
    private Integer invoiceType;
    @ApiModelProperty("广告主主体曾用名")
    private String formerName;
}
