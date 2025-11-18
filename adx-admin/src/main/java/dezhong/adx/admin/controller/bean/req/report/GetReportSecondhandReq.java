package com.dezhong.adx.admin.controller.bean.req.report;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;


/**
 * Created by Szl on 2022/08/11 21:45
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class GetReportSecondhandReq extends PageReq {
    @ApiModelProperty("按小时显示：0、按天显示：1、按月显示：2、注：若不提供则返回null")
    private Integer showType;

    @ApiModelProperty(value = "开始时间如：2022081122 注：若不提供则返回null")
    private Integer startTime;

    @ApiModelProperty(value = "结束时间如：2022081122 注：若不提供则返回null")
    private Integer endTime;

    @ApiModelProperty(value = "渠道Id")
    private Integer channelId;

    @ApiModelProperty(value = "渠道广告位Id")
    private Integer slotId;

    @ApiModelProperty(value = "预算Id")
    private Integer dspId;

    @ApiModelProperty(value = "预算广告位Id")
    private Integer dspSlotId;
}
