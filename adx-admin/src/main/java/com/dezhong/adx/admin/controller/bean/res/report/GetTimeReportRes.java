package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author by cjf on 2021/10/08.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class GetTimeReportRes extends BaseReportRes {
    @ApiModelProperty("dsp广告名称")
    private String dspSlotName;

    @ApiModelProperty("广告位名称")
    private String slotName;

    @ApiModelProperty("渠道广告编号")
    private String slotId;

    @ApiModelProperty("渠道名称")
    private String channelName;

    @ApiModelProperty("DAU请求数")
    private Integer dauReqSmt;
}
