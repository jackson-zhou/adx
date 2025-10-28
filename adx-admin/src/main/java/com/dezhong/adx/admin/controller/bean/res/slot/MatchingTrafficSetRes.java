package com.dezhong.adx.admin.controller.bean.res.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author Szl
 * @date 2021/12/27 17:42
 */
@Data
public class MatchingTrafficSetRes {
    @ApiModelProperty("广告编号")
    private Integer slotId;

    @ApiModelProperty("dsp广告编号")
    private Integer dspSlotId;

    @ApiModelProperty("流量大小")
    private Integer flowSize;

    @ApiModelProperty("消耗大小")
    private Integer showSmt;

    @ApiModelProperty("渠道编号")
    private Integer channelId;

    @ApiModelProperty("渠道名称")
    private String channelName;

    @ApiModelProperty("广告名称")
    private String slotName;

    @ApiModelProperty("dspId")
    private Integer dspId;

    @ApiModelProperty("dsp名称")
    private String dspName;

    @ApiModelProperty("dsp广告名称")
    private String dspSlotName;
}
