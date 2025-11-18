package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author by cjf on 2021/04/19.
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GetChannelRealReportRes extends BaseReportRes {
    @ApiModelProperty("渠道编号")
    private Integer channelId;
    @ApiModelProperty("渠道名称")
    private String channelName;
    @ApiModelProperty("广告位名称")
    private String slotName;
    @ApiModelProperty("广告位ID")
    private String slotId;

    @ApiModelProperty("时间")
    private Integer timeHour;
}
