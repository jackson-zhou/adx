package com.dezhong.adx.admin.controller.bean.res.log;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Szl
 * @date 2022/2/22 16:21
 */
@Data
public class GetLogBidRes {
    @ApiModelProperty("时间")
    private Integer timeHour;
    @ApiModelProperty("渠道编号")
    private Integer channelId;
    @ApiModelProperty("渠道名称")
    private String channelName;
    @ApiModelProperty("DSP编号")
    private Integer dspId;
    @ApiModelProperty("DSP名称")
    private String dspName;
    @ApiModelProperty("广告位编号")
    private Integer slotId;
    @ApiModelProperty("广告位名称")
    private String slotName;
    @ApiModelProperty("DSP广告位编号")
    private Integer dspSlotId;
    @ApiModelProperty("DSP广告位名称")
    private String dspSlotName;
    @ApiModelProperty("缺少参数原因")
    private String reason;
    @ApiModelProperty("请求数据")
    private String reqBody;
    @ApiModelProperty("DSP请求数据")
    private String dspReqBody;
}
