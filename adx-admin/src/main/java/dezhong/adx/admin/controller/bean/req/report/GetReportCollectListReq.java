package com.dezhong.adx.admin.controller.bean.req.report;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import jakarta.validation.constraints.NotBlank;

/**
 * @author Szl
 * @date 2022/3/17 15:45
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GetReportCollectListReq extends PageReq {
    @NotBlank(message = "开始时间不能为空")
    @ApiModelProperty(value = "开始时间到月份 202203",required = true, dataType = "String")
    private String startTime;

    @NotBlank(message = "结束时间不能为空到月份 202204")
    @ApiModelProperty(value = "结束时间",required = true, dataType = "String")
    private String endTime;

    @ApiModelProperty("提供 渠道编号")
    private Integer channelId;

    @ApiModelProperty("结算方式(1:CPM,2:CPD,3:CPC)")
    private Integer settleWay;

    @ApiModelProperty("提供 展示状态 0-已展示，1-未展示")
    private Integer isShow;

    @ApiModelProperty("提供 付款状态 0-已付款，1-不通过，2-待审核/审核中，3-待提现/申请提现")
    private Integer isAccount;

    @ApiModelProperty("渠道主体id")
    private Integer channelSubject;
}
