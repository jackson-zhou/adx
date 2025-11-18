package com.dezhong.adx.admin.controller.bean.res.report;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author by cjf on 2021/04/19.
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class GetChannelDetailReportRes extends BaseReportRes {
    @ApiModelProperty("渠道编号")
    private Integer channelId;
    @ApiModelProperty("渠道名称")
    private String channelName;
    @ApiModelProperty("DSP编号")
    private Integer dspId;
    @ApiModelProperty("DSP名称")
    private String dspName;
    @ApiModelProperty("应用编号")
    private Integer appId;
    @ApiModelProperty("广告位编号")
    private String slotId;
    @ApiModelProperty("广告位名称")
    private String slotName;
    @ApiModelProperty("DSP广告位编号")
    private Integer dspSlotId;
    @ApiModelProperty("DSP广告位Code")
    private String dspSlotCode;
    @ApiModelProperty("DSP广告位名称")
    private String dspSlotName;

    @ApiModelProperty("请求DAU")  // slot --> dspSlot    dau数
    private Integer dauReqSmt;

}
