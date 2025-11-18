package com.dezhong.adx.admin.controller.bean.req.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * Created by Szl on 2021/10/21 15:57
 */
@Data
public class IsRightReq {
    @ApiModelProperty("必须 提供 报表唯一编号")
    private Integer reportId;

    @ApiModelProperty("必须 提供对账状态 0-已对账，1-部分对账，2-未对账")
    private Integer state;

    @ApiModelProperty("必须 提供时间如：202202")
    private Integer reportDate;

    @ApiModelProperty("必须 提供渠道编号")
    private Integer channelId;

    @ApiModelProperty("必须 提供结算方式(1:CPM,2:CPD,3:CPA)")
    private Integer settleWay;
}
