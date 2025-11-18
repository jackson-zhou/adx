package com.dezhong.adx.admin.controller.bean.req.slot;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author by cjf on 2023/03/17.
 */
@Data
public class GetClkCoordReq {
    @ApiModelProperty("渠道广告位编号")
    private Integer slotId;

    @ApiModelProperty("DSP广告位编号")
    private Integer dspSlotId;

    @ApiModelProperty(value = "时间", required = true)
    private Integer date;

    @ApiModelProperty(value = "条数", required = true)
    private Integer limit;
}
