package com.dezhong.adx.admin.controller.bean.req.report;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Created by Szl on 2021/10/28 11:55
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class MediaReconciliationReq extends PageReq {
    @ApiModelProperty("开票状态 0-已开票 1-未开票")
    private Integer isTicket;

    @ApiModelProperty("结算状态 0-已结算 1-未结算")
    private Integer  isAccount;

    @ApiModelProperty("开始时间 格式 20211001")
    private Integer startTime;

    @ApiModelProperty("结束时间 格式 20211001")
    private Integer finishTime;
}
