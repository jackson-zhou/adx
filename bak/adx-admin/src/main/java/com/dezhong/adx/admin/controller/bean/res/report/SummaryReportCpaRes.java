package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author by cjf on 2024/05/17.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class SummaryReportCpaRes extends BaseReportCpaRes {

    @ApiModelProperty("渠道编号")
    private Integer channelId;
    @ApiModelProperty("渠道名称")
    private String channelName;
    @ApiModelProperty("DSP编号")
    private Integer dspId;
    @ApiModelProperty("DSP名称")
    private String dspName;
    @ApiModelProperty("DSP链接编号")
    private Integer linkId;
    @ApiModelProperty("DSP链接名称")
    private String linkName;
    @ApiModelProperty("渠道链接编号")
    private Integer monitorId;
    @ApiModelProperty("渠道链接名称")
    private String monitorName;
}
