package com.dezhong.adx.admin.controller.bean.req.slot;

import com.dezhong.adx.admin.controller.bean.req.PageReq;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author by cjf on 2021/08/06.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class GetChannelSlotReportReq extends PageReq {
    @ApiModelProperty("应用编号")
    private Integer appId;
    @ApiModelProperty("广告位编号")
    private Integer slotId;
    @ApiModelProperty("开始时间 yyyyMMdd")
    private String startTime;
    @ApiModelProperty("结束时间 yyyyMMdd")
    private String endTime;
    @ApiModelProperty("是否是日期显示，0-否，1-是")
    private Integer isDate;
}
