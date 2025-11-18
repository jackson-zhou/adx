package com.dezhong.adx.admin.controller.bean.req.report;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Created by Szl on 2021/10/24 9:59
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GetConfluenceListReq extends PageReq {
    @ApiModelProperty("渠道名称 提供 渠道Id")
    private Integer channelId;

    @ApiModelProperty("是否结算（0-已结算，1-未结算）")
    private Integer isAccount;

    @ApiModelProperty("对账状态（0-已对账，1-部分对账，2-未对张)")
    private Integer isRight;

    @ApiModelProperty("时间段查询 提供 开始查询时间 开始：202110 ")
    private Integer startTime;

    @ApiModelProperty("时间端查询 提供 结束查询时间 结束：202201")
    private Integer endTime;
}
