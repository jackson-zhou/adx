package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author zby  2022/6/1 19:18
 */
@Data
public class DownCoordDefineListReq{

    @ApiModelProperty("渠道编号")
    private Integer channelId;

    @ApiModelProperty("DSP编号")
    private Integer dspId;

    @ApiModelProperty("渠道广告位编号")
    private Integer slotId;

    @ApiModelProperty("DSP广告位编号")
    private Integer dspSlotId;

    @ApiModelProperty(value = "开始时间", required = true)
    private Integer startTime;

    @ApiModelProperty(value = "结束时间", required = true)
    private Integer endTime;

    @ApiModelProperty("1.正常  2.时  3.日  4.月 ")
    private Integer showType;
}
